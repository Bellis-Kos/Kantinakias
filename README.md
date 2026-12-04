# Kantinakias

## JWT configuration

Set `JWT_SECRET` to a Base64-encoded random key that decodes to at least 32 bytes
before generating or validating tokens. For example, generate one with
`openssl rand -base64 32`. The secret is intentionally not stored in the repository.
`JWT_EXPIRATION_MS` optionally configures token lifetime in milliseconds; it defaults
to 86400000 (24 hours).

## Authentication API

Authentication endpoints are:

- `POST /api/auth/register` with `{"email":"user@example.com","password":"..."}`.
  Creates a `CUSTOMER` account, stores a BCrypt password hash, and returns
  `201 Created` with `{"token":"<jwt>"}`.
- `POST /api/auth/login` with the same email/password fields. Returns
  `200 OK` with `{"token":"<jwt>"}`. Invalid credentials return `401 Unauthorized`;
  an email that is already registered returns `409 Conflict`.

All other requests require `Authorization: Bearer <jwt>`. A datasource must be
configured for registration, login, and authenticated requests to access users.

Registration and login DTOs validate email and password fields. Swagger/OpenAPI
is available at `/swagger-ui/index.html` when the application is running.