package com.chronotrace.service;

import com.chronotrace.model.SystemSnapshot;
import com.chronotrace.model.TraceEvent;
import com.chronotrace.repository.TraceEventRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class TimeReplayService {

    private final TraceEventRepository repository;

    public TimeReplayService(TraceEventRepository repository) {
        this.repository = repository;
    }

    public SystemSnapshot replayUntil(Instant timestamp) {
        List<TraceEvent> events = repository.findByOccurredAtBeforeOrderByOccurredAtAsc(timestamp);
        return new SystemSnapshot(timestamp, events.size(), events);
    }

    public SystemSnapshot replayBetween(Instant from, Instant to) {
        List<TraceEvent> events = repository.findByOccurredAtBetweenOrderByOccurredAtAsc(from, to);
        return new SystemSnapshot(to, events.size(), events);
    }

    public List<TraceEvent> replayByType(String eventType) {
        return repository.findByEventTypeOrderByOccurredAtAsc(eventType);
    }
}
