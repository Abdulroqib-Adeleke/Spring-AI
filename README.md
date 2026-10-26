# Spring AI Ollama Chat

A small Spring Boot app that sends a text prompt to a local [Ollama](https://ollama.com) model through Spring AI and returns the reply over a REST endpoint. Every endpoint is protected by GitHub OAuth sign-in.

## Requirements

- Java 21
- [Ollama](https://ollama.com/download) installed and running (default: `http://localhost:11434`)
- A model pulled locally, e.g. `ollama pull llama3.2`
- A GitHub OAuth App (see [Authentication](#authentication-github-oauth))

## Authentication (GitHub OAuth)

The app uses Spring Security's OAuth2 login with GitHub as the provider. All requests, including the landing page and Swagger UI, require you to be signed in.

### 1. Create a GitHub OAuth App

1. Go to GitHub → **Settings** → **Developer settings** → **OAuth Apps** → **New OAuth App**.
2. Fill in:
   - **Homepage URL:** `http://localhost:8080`
   - **Authorization callback URL:** `http://localhost:8080/login/oauth2/code/github`
3. Register the app, then click **Generate a new client secret**.
4. Copy the **Client ID** and the **Client secret**.

### 2. Provide the credentials

The credentials are read from the `client-id` and `client-secret` properties, so pass them as environment variables. Don't hardcode them in `application.properties` or commit them.

### How it works

- Opening any page while signed out sends you to GitHub to sign in.
- After you approve, GitHub redirects back to `/login/oauth2/code/github` and you're returned to the page you asked for.
- The session is kept with a cookie. Command-line clients like `curl` have no session, so they are redirected to GitHub instead of getting a reply. Use a browser, or reuse the browser's session cookie.

## Run

The model name and the OAuth credentials are required:

```bash
# macOS / Linux
MODEL=llama3.2 CLIENT_ID=<your-client-id> CLIENT_SECRET=<your-client-secret> ./mvnw spring-boot:run

# Windows (PowerShell)
$env:MODEL="llama3.2"; $env:CLIENT_ID="<your-client-id>"; $env:CLIENT_SECRET="<your-client-secret>"; .\mvnw.cmd spring-boot:run
```

The app starts on `http://localhost:8080`. Open it in a browser and sign in with GitHub.

## API

All endpoints require a signed-in session.

| Method | Path                  | Description                          |
| ------ | --------------------- | ------------------------------------ |
| GET    | `/`                   | Landing page listing the endpoints   |
| GET    | `/api/chat/{prompt}`  | Send a prompt, get the model's reply |

After signing in, open `http://localhost:8080/api/chat/Why%20is%20the%20sky%20blue` in the same browser.

Interactive docs (Swagger UI): `http://localhost:8080/swagger-ui/index.html`

## Configuration

| Property        | Description                                          | Default |
| --------------- | ---------------------------------------------------- | ------- |
| `model`         | Ollama model name used for chat (required)           | none    |
| `client-id`     | GitHub OAuth App client ID (required)                | none    |
| `client-secret` | GitHub OAuth App client secret (required)            | none    |

## Project structure

```
src/main/java/com/spring/ai/
├── AiApplication.java                # entry point
├── controller/
│   ├── ChatController.java           # GET /api/chat/{prompt}
│   └── LandingController.java        # GET /
├── security/SecurityConfig.java      # requires login on every request, GitHub OAuth2
└── service/ChatService.java          # calls the Ollama chat model
```

## Built with

Spring Boot 4 · Spring AI · Spring Security (OAuth2 Client) · Ollama · springdoc-openapi