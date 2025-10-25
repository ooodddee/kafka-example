# kafka-example

A small Spring Boot example demonstrating producing and consuming messages with Kafka.

## Requirements
- Java 17
- Docker (optional, for running a local Kafka broker) or a running Kafka at `localhost:9092`

## Quick start
1. Make the Maven wrapper executable (required once):

```bash
chmod +x mvnw
```

2. Start a Kafka broker (example using Docker Compose is recommended). For a quick test you can run your own Kafka or use docker images.

3. Run the application:

```bash
./mvnw spring-boot:run
```

4. Publish a message via REST:

```bash
curl -X POST http://localhost:8080/api/v1/messages/publish \
  -H "Content-Type: application/json" \
  -d '{"message":"hello Kafka"}'
```

## Configuration
- Kafka bootstrap servers can be overridden with the environment variable `SPRING_KAFKA_BOOTSTRAP_SERVERS` (default: `localhost:9092`).
- On application startup the app sends 100 bootstrap messages to `amigoscode` by default. To disable this (for CI or tests), set `app.bootstrap-messages=false`.

## Tests
Run tests with:

```bash
./mvnw test
```

In tests the bootstrap messages are disabled by default via test configuration.

## Notes
- Ensure `mvnw` has the executable bit set locally before attempting to run it or pushing the repo to CI.
- You may want to add a CI workflow to run tests and/or start an embedded Kafka for integration tests.
