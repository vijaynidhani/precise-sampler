# CPC Code Sample

Spring Boot sample project for CPC.

## Requirements
- Java 17+
- Maven 3.8+

## Run
```
mvn spring-boot:run
```

## Test
```
mvn test
```

## Endpoint
GET `/endpoint1` accepts optional query params: `id`, `name`, `department`, `email`.

Example:
```
curl "http://localhost:8080/endpoint1?id=1&name=Alex&department=HR&email=alex@example.com"
```

## Docker
Build and run the app container:
```
docker build -t cpc-app .
docker run --rm -p 8080:8080 cpc-app
```

Build and run with Nginx reverse proxy:
```
docker compose up --build
```

Nginx listens on port 8081 and forwards POST requests to the app's GET endpoint.

## Nginx POST to GET
JSON body:
```
curl.exe -X POST "http://localhost:8081/endpoint1" \
	-H "Content-Type: application/json" \
	-d "{\"id\":\"1\",\"name\":\"Alex\",\"department\":\"HR\",\"email\":\"alex@example.com\"}"
```
