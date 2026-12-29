# Link Shortly

A Java Spring Boot application for shortening URLs and redirecting visitors to the original address.

## Stack

Java 17 · Spring Boot 3.5.3 · Maven · Spring Data JPA · PostgreSQL

## Getting started

Install Java 17, Git and PostgreSQL, then clone the repository:

```bash
git clone https://github.com/Suhrob9975/Link-Shortly.git
cd Link-Shortly
```

Create a local PostgreSQL database and supply its connection details through environment variables (use your own credentials).

PowerShell:

```powershell
$env:SPRING_DATASOURCE_URL="jdbc:postgresql://localhost:5432/linkshortly"
$env:SPRING_DATASOURCE_USERNAME="your_local_user"
$env:SPRING_DATASOURCE_PASSWORD="your_local_password"
.\mvnw.cmd spring-boot:run
```

Linux/macOS:

```bash
export SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/linkshortly
export SPRING_DATASOURCE_USERNAME=your_local_user
export SPRING_DATASOURCE_PASSWORD=your_local_password
./mvnw spring-boot:run
```

Open http://localhost:8080. The returned short URL uses the server's local IP address; it may not be accessible outside your local network.

## API

| Method | Path | Purpose |
| --- | --- | --- |
| POST | `/api/shorten` | Create a short URL from a JSON body with a `url` field |
| GET | `/r/{shortCode}` | Redirect to the original URL (302), or return 404 for an unknown code |

Example request:

```json
{"url":"https://example.com"}
```

Only absolute HTTP or HTTPS URLs with a valid host, no embedded credentials, and at most 255 characters are accepted. Invalid inputs return HTTP 400, including previously stored invalid destinations.

## Build

Use the Maven wrapper: `./mvnw clean package` (Windows: `mvnw.cmd clean package`). A reachable PostgreSQL database may be required for integration tests.

## Development notes

This is a development project, not a production-ready public redirect service. Before public deployment, configure a public base URL, validate redirect destinations, add abuse controls, protect database credentials and review generated build artifacts.

## Contributing

Issues and pull requests are welcome. Describe the change and how you verified it.
