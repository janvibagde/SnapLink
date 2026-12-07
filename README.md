# SnapLink - URL Shortener with Click Analytics

A full-stack URL shortener built with Java, Spring Boot and MySQL. Paste a long link, get a short one, and track how many times it was opened.

**Live demo:** TUMHARA-LINK
(Hosted on a free plan, so the first load may take up to a minute.)

## Features
- Shorten any URL into a short code
- Custom alias support with duplicate check
- 302 redirect from the short link to the original URL
- Click tracking (time and device type) for every redirect
- Analytics API with total clicks and device-wise counts
- Input validation and global exception handling (400, 404, 409, 410)
- Responsive UI with dark/light theme, Copy, Share and Open buttons

## Tech Stack
- Backend: Java 21, Spring Boot, Spring Data JPA (Hibernate)
- Database: MySQL (TiDB Cloud in production)
- Frontend: HTML, CSS, JavaScript
- Deployment: Docker on Render

## API Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/urls` | Create a short link (body: `originalUrl`, optional `customAlias`) |
| GET | `/{shortCode}` | Redirect to the original URL and log the click |
| GET | `/api/analytics/{shortCode}` | Total clicks and device-wise click counts |

## How the short code is generated
When a URL is saved, the database gives it a unique numeric id. That id is converted to Base62 (0-9, a-z, A-Z), which becomes the short code. Since ids are unique, the codes never collide.

## Architecture
Controller -> Service -> Repository -> MySQL. Request DTOs are validated with Bean Validation, and a global exception handler returns clean error messages.

## Run locally
1. Install Java 21 and MySQL, and create a database named `urlshortener`.
2. Set these environment variables (or edit `application.properties`):
   - `DB_URL` (default: `jdbc:mysql://localhost:3306/urlshortener`)
   - `DB_USERNAME` (default: `root`)
   - `DB_PASSWORD`
   - `BASE_URL` (default: `http://localhost:8080`)
3. Run `UrlshortenerApplication` from your IDE, or use `mvn spring-boot:run`.
4. Open `http://localhost:8080`.

## Future improvements
- User login and per-user link history
- Day-wise analytics chart
- Caching for faster redirects
- Link expiry from the UI
