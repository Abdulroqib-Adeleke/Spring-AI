# Spring AI Ollama Chat

A small Spring Boot app that sends a text prompt to a local [Ollama](https://ollama.com) model through Spring AI and returns the reply over a REST endpoint.

## Requirements

- Java 21
- [Ollama](https://ollama.com/download) installed and running (default: `http://localhost:11434`)
- A model pulled locally, e.g. `ollama pull llama3.2`

## Run

The model name is required and is read from the `model` property:

```bash
# macOS / Linux
MODEL=llama3.2 ./mvnw spring-boot:run

# Windows (PowerShell)
$env:MODEL="llama3.2"; .\mvnw.cmd spring-boot:run
```

The app starts on `http://localhost:8080`.

## API

| Method | Path                  | Description                          |
| ------ | --------------------- | ------------------------------------ |
| GET    | `/api/chat/{prompt}`  | Send a prompt, get the model's reply |

```bash
curl "http://localhost:8080/api/chat/Why%20is%20the%20sky%20blue"
```

Interactive docs (Swagger UI): `http://localhost:8080/swagger-ui/index.html`

## Configuration

| Property                          | Description                                   | Default                  |
| --------------------------------- | --------------------------------------------- | ------------------------ |
| `model`                           | Ollama model name used for chat (required)    | none                     |

## Project structure

```
src/main/java/com/spring/ai/
├── AiApplication.java          # entry point
├── controller/ChatController.java   # GET /api/chat/{prompt}
└── service/ChatService.java         # calls the Ollama chat model
```

## Built with

Spring Boot 4 · Spring AI  · Ollama · springdoc-openapi