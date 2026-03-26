package com.chronotrace.controller;

import com.chronotrace.model.SystemSnapshot;
import com.chronotrace.model.TraceEvent;
import com.chronotrace.service.EventRecorderService;
import com.chronotrace.service.TimeReplayService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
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
                Instant.parse(body.get("occurredAt"))));
    }

    @GetMapping("/snapshot")
    public ResponseEntity<SystemSnapshot> snapshot(@RequestParam String timestamp) {
        return ResponseEntity.ok(replayer.replayUntil(Instant.parse(timestamp)));
    }

    @GetMapping("/replay")
    public ResponseEntity<SystemSnapshot> replay(@RequestParam String from, @RequestParam String to) {
        return ResponseEntity.ok(replayer.replayBetween(Instant.parse(from), Instant.parse(to)));
    }

    @GetMapping("/events")
    public ResponseEntity<List<TraceEvent>> byType(@RequestParam String type) {
        return ResponseEntity.ok(replayer.replayByType(type));
    }
}
