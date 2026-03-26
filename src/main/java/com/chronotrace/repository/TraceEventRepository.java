package com.chronotrace.repository;

import com.chronotrace.model.TraceEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface TraceEventRepository extends JpaRepository<TraceEvent, Long> {

    List<TraceEvent> findByOccurredAtBeforeOrderByOccurredAtAsc(Instant timestamp);

    List<TraceEvent> findByOccurredAtBetweenOrderByOccurredAtAsc(Instant from, Instant to);

    List<TraceEvent> findByEventTypeOrderByOccurredAtAsc(String eventType);
}
