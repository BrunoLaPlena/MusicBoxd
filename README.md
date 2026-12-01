# MusicBoxd

MusicBoxd is a personal music discovery and rating application inspired by Letterboxd. The MVP supports public Spotify track discovery, track details and community ratings, MusicBoxd accounts, and personal track ratings.

## Repository Structure

- `frontend/` — Angular web application.
- `backend/` — Spring Boot REST API.
- `docs/` — requirements, architecture, roadmap, development environment, and Architecture Decision Records.

## Prerequisites

- Java 21.
- Node.js and npm.
- PostgreSQL 18.

Detailed verified local versions and database setup are maintained in [docs/DEVELOPMENT_ENVIRONMENT.md](docs/DEVELOPMENT_ENVIRONMENT.md).

## Local Configuration

The backend imports a local `backend/.env` file. It must provide the database password through `DB_PASSWORD`; optional `DB_URL` and `DB_USERNAME` values can override the local defaults. Do not commit this file or any credentials.

## Common Commands

From `frontend/`:

```bash
npm start
npm test
npm run build
```

From `backend/`:

```powershell
.\mvnw.cmd test
```

## Documentation

- [Requirements](docs/REQUIREMENTS.md)
- [Architecture](docs/ARCHITECTURE.md)
- [Roadmap](docs/ROADMAP.md)
- [Development environment](docs/DEVELOPMENT_ENVIRONMENT.md)
- [Architecture Decision Records](docs/decisions/)
