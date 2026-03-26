package com.chronotrace.model;

import java.time.Instant;
import java.util.List;

public record SystemSnapshot(
        Instant asOf,
        long totalEvents,
        List<TraceEvent> events
) {}
