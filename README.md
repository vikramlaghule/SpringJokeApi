# SpringJokeApi

A simple Spring Boot REST API that provides random jokes in JSON format. This project demonstrates basic REST API development using Spring Boot.

## Features
- Generate random jokes through a REST endpoint.
- Return responses in JSON format.
- Simple and lightweight REST API.
- Easy to run and test locally.

## Tech Stack
- Java
- Spring Boot
- Spring Web
- REST API
- Maven

## API Endpoint

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/joke` | Returns a random joke |

## Sample Response

```json
{
  "joke": "Why do programmers prefer dark mode? Because light attracts bugs!"
}
```

## Project Setup

1. Clone the repository.
2. Open the project in your preferred IDE.
3. Wait for Maven dependencies to download.
4. Run the Spring Boot application.

## Run the Application

The application runs on port `8080` by default.

Open the following URL in your browser or Postman:

`http://localhost:8080/api/joke`

## Testing

You can test the API using:
- Postman
- Web Browser
- cURL

## Future Improvements
- Add multiple joke categories.
- Improve API response structure.
- Add exception handling.
- Implement additional REST endpoints.

## Author
Vikram Laghule
