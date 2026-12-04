# Kantinakias

## Local MVP

The application starts with an in-memory H2 database by default. Data is cleared
when the application stops. For PostgreSQL, set `SPRING_DATASOURCE_URL`,
`SPRING_DATASOURCE_USERNAME`, and `SPRING_DATASOURCE_PASSWORD`.

Set `JWT_SECRET` to a Base64-encoded random key that decodes to at least 32 bytes
before generating or validating tokens. Generate one with `openssl rand -base64 32`.

```powershell
$env:JWT_SECRET = '<base64-key>'
.\mvnw.cmd spring-boot:run
```

## Authentication API

- `POST /api/auth/register` with `{"email":"user@example.com","password":"password123"}`.
  Creates a `CUSTOMER` account and returns `201 Created` with `{"token":"<jwt>"}`.
- `POST /api/auth/login` with the same email/password fields. Returns `200 OK`
  with `{"token":"<jwt>"}`. Invalid credentials return `401 Unauthorized`;
  an existing email returns `409 Conflict`.
- `GET /api/auth/me` returns the authenticated user's email and role.

Send the token as `Authorization: Bearer <jwt>` for protected endpoints.
Registration currently creates customer accounts only; owner onboarding and
store/order workflows are not part of this initial stage.

Run the test suite with `.\mvnw.cmd test`.