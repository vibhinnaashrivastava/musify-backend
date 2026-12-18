# Musify API

Spring Boot backend for the Musify music streaming application.

## Features

- JWT authentication (login/register)
- Invite-key admin registration (`/api/auth/register-admin`)
- Role-based authorization (`USER`, `ADMIN`)
- Album/song/podcast CRUD
- Multipart media upload to Cloudinary
- MySQL persistence with Spring Data JPA

## Tech stack

- Java 25
- Spring Boot 4.1.2
- Spring Security + JWT (JJWT)
- Spring Data JPA / Hibernate
- MySQL
- Cloudinary
- Maven

## Required environment variables

| Variable | Description |
|---|---|
| `SQL_PASSWORD` | MySQL password |
| `JWT_SECRET` | Secret key for signing JWTs |
| `CLOUDINARY_CLOUD_NAME` | Cloudinary cloud name |
| `CLOUDINARY_API_KEY` | Cloudinary API key |
| `CLOUDINARY_API_SECRET` | Cloudinary API secret |
| `ADMIN_SIGNUP_KEY` | Admin signup invite key (default: `musify-admin-2026`) |
| `DB_URL` | JDBC URL (default: `jdbc:mysql://localhost:3306/musify`) |
| `DB_USERNAME` | DB username (default: `root`) |
| `CORS_ALLOWED_ORIGINS` | Comma-separated allowed origins/patterns (default: `*`) |

## Run locally

1. Create a MySQL database named `musify`.
2. Set the required environment variables.
3. Run:

```bash
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

API base URL: `http://localhost:8080`

## Seeded admin (created on startup if missing)

- Email: `adminmusify@gmail.com`
- Password: `Admin@123`

> Change/remove seeded credentials before any real production deployment.

## Deploy notes

- Deploy as a Java/Spring Boot service (Render, Railway, Fly.io, etc.). Vercel is not suitable for this backend.
- Use a managed MySQL database and set `DB_URL` / `DB_USERNAME` / `SQL_PASSWORD`.
- Set `CORS_ALLOWED_ORIGINS` to your frontend URL (for example `https://your-app.vercel.app`).
- Set a strong `JWT_SECRET` and a private `ADMIN_SIGNUP_KEY`.
