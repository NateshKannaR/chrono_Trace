# ChronoTrace

ChronoTrace is a Spring Boot API for recording timestamped events and reconstructing snapshots. The default H2 database runs in memory and resets when the application restarts.

## Run locally

Install JDK 25 and Maven, then run:

```sh
mvn verify
mvn spring-boot:run
```

Record a backdated event, then request a snapshot at a later time:

```sh
curl --fail-with-body -sS http://localhost:8080/api/trace/record/at \
  -H 'Content-Type: application/json' \
  --data '{"eventType":"STATUS_CHANGED","source":"sensor-1","payload":"ready","occurredAt":"2026-01-01T00:00:00Z"}'
curl --fail-with-body -sS 'http://localhost:8080/api/trace/snapshot?timestamp=2026-01-01T00:01:00Z'
```

The service also exposes `POST /api/trace/record` for events timestamped at ingestion, `GET /api/trace/replay?from=…&to=…` for time ranges, and `GET /api/trace/events?type=…` for events of a specific type. Use ISO 8601 timestamps with an explicit offset.
