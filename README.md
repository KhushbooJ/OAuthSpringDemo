# OAuth Spring Demo

A minimal Spring Boot application demonstrating OAuth 2.0 login with Google using Spring Security.

## What It Does

- Protects endpoints with OAuth 2.0 authentication via Google
- Exposes a public endpoint accessible without login
- Exposes a private endpoint that requires Google login and returns the authenticated user's email

## Endpoints

| Endpoint | Access | Description |
|---|---|---|
| `GET /api/public` | Public | Returns a plain text response, no auth required |
| `GET /api/private` | Authenticated | Returns a greeting with the logged-in user's email |

## Tech Stack

- Java 17
- Spring Boot 4.1.0
- Spring Security
- Spring Security OAuth2 Client
- Spring MVC

## Setup

### 1. Create a Google OAuth 2.0 Client

1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Navigate to **APIs & Services > Credentials**
3. Click **Create Credentials > OAuth 2.0 Client ID**
4. Set the application type to **Web application**
5. Add `http://localhost:8080/login/oauth2/code/google` as an authorized redirect URI
6. Copy the generated **Client ID** and **Client Secret**

### 2. Configure Credentials

Open `src/main/resources/application.yml` and replace the placeholder values:

```yaml
spring:
  security:
    oauth2:
      client:
        registration:
          google:
            client-id: YOUR_CLIENT_ID
            client-secret: YOUR_CLIENT_SECRET
```

### 3. Run the Application

```bash
./mvnw spring-boot:run
```

The app starts on `http://localhost:8080`.

## How It Works

Visiting `/api/private` redirects unauthenticated users to Google's login page. After successful authentication, Google redirects back to the app with an authorization code, which Spring Security exchanges for an access token and user info. The user's email is then available via the `OAuth2AuthenticationToken` principal.

`/api/public` is open to all requests and bypasses the OAuth flow entirely.

## Project Structure

```
src/
└── main/
    ├── java/com/example/khush/demo/
    │   ├── OAuthSpringDemoApplication.java      # Entry point
    │   ├── config/
    │   │   └── AuthorizationSecurityConfig.java # Security filter chain
    │   └── controller/
    │       └── MainController.java              # API endpoints
    └── resources/
        └── application.yml                      # OAuth2 client config
```