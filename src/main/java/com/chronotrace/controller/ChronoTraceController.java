package com.chronotrace.controller;

import com.chronotrace.model.SystemSnapshot;
import com.chronotrace.model.TraceEvent;
import com.chronotrace.service.EventRecorderService;
import com.chronotrace.service.TimeReplayService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/trace")
public class ChronoTraceController {

    private final EventRecorderService recorder;
    private final TimeReplayService replayer;

    public ChronoTraceController(EventRecorderService recorder, TimeReplayService replayer) {
        this.recorder = recorder;
        this.replayer = replayer;
    }

    @PostMapping("/record")
    public ResponseEntity<TraceEvent> record(@RequestBody Map<String, String> body) {
        return ResponseEntity.ok(recorder.record(body.get("eventType"), body.get("source"), body.get("payload")));
    }

    @PostMapping("/record/at")
    public ResponseEntity<TraceEvent> recordAt(@RequestBody Map<String, String> body) {
        return ResponseEntity.ok(recorder.recordAt(
                body.get("eventType"), body.get("source"), body.get("payload"),
                parseTimestamp("occurredAt", body.get("occurredAt"))));
    }

    @GetMapping("/snapshot")
    public ResponseEntity<SystemSnapshot> snapshot(@RequestParam String timestamp) {
        return ResponseEntity.ok(replayer.replayUntil(parseTimestamp("timestamp", timestamp)));
    }

    @GetMapping("/replay")
    public ResponseEntity<SystemSnapshot> replay(@RequestParam String from, @RequestParam String to) {
        return ResponseEntity.ok(replayer.replayBetween(parseTimestamp("from", from), parseTimestamp("to", to)));
    }

    @GetMapping("/events")
    public ResponseEntity<List<TraceEvent>> byType(@RequestParam String type) {
        return ResponseEntity.ok(replayer.replayByType(type));
    }

    private Instant parseTimestamp(String field, String value) {
        if (value == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, field + " is required");
        }
        try {
            return Instant.parse(value);
        } catch (DateTimeParseException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, field + " must be an ISO 8601 timestamp", ex);
        }
    }
}
