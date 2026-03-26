package com.chronotrace.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class TraceEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String eventType;

    @Column(nullable = false)
    private String source;

    @Column(columnDefinition = "TEXT")
    private String payload;

    @Column(nullable = false)
    private Instant occurredAt;

    protected TraceEvent() {}

    public TraceEvent(String eventType, String source, String payload, Instant occurredAt) {
        this.eventType = eventType;
        this.source = source;
        this.payload = payload;
        this.occurredAt = occurredAt;
    }

    public Long getId() { return id; }
    public String getEventType() { return eventType; }
    public String getSource() { return source; }
    public String getPayload() { return payload; }
    public Instant getOccurredAt() { return occurredAt; }
}
