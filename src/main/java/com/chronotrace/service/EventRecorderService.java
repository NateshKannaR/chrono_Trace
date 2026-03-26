package com.chronotrace.service;

import com.chronotrace.model.TraceEvent;
import com.chronotrace.repository.TraceEventRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class EventRecorderService {

    private final TraceEventRepository repository;

    public EventRecorderService(TraceEventRepository repository) {
        this.repository = repository;
    }

    public TraceEvent record(String eventType, String source, String payload) {
        return repository.save(new TraceEvent(eventType, source, payload, Instant.now()));
    }

    public TraceEvent recordAt(String eventType, String source, String payload, Instant occurredAt) {
        return repository.save(new TraceEvent(eventType, source, payload, occurredAt));
    }
}
