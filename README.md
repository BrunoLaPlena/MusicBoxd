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

## Local Development

1. Start PostgreSQL if it is not already running:

   ```powershell
   Get-Service postgresql-x64-18
   Start-Service postgresql-x64-18
   ```

   Starting the Windows service may require an elevated terminal.

2. Ensure `backend/.env` exists and provides `DB_PASSWORD`. The default database connection is `musicboxd` on `localhost:5432` using `musicboxd_app`; see [the development environment guide](docs/DEVELOPMENT_ENVIRONMENT.md) for the detailed setup.

3. In one terminal, start the backend:

   ```powershell
   cd backend
   .\mvnw.cmd spring-boot:run
   ```

   After it starts, manually verify the health endpoint at [http://localhost:8080/actuator/health](http://localhost:8080/actuator/health). The endpoint should report `UP`.

4. In a second terminal, start the frontend:

   ```bash
   cd frontend
   npm start
   ```

   Open [http://localhost:4200](http://localhost:4200) to access the Angular application. Confirm the backend health endpoint and frontend independently after starting them locally.

## Common Commands

From `frontend/`:

```bash
npm test
npm run build
```

From `backend/`:

```powershell
.\mvnw.cmd test
```

Run backend tests from the `backend/` directory as functionality is developed. The default Spring Boot context-loading test is a useful startup and configuration smoke test, but meaningful business-logic, endpoint, and database tests are also required when those areas are implemented.

## Development Workflow

`main` is the stable branch. Use short-lived branches for meaningful work:

- `feature/<description>` for new functionality.
- `fix/<description>` for bug fixes.
- `docs/<description>` for documentation changes.

Small changes that do not justify a separate branch may be committed directly to `main`.

Use the lightweight Conventional Commits format `type(scope): description`. The most useful types are `feat`, `fix`, `docs`, `test`, `refactor`, and `chore`. Keep commits focused on logical changes; no additional restriction on commit size or frequency applies.

Once a feature or fix is implemented and tested, merge its branch into `main`. Pull requests are optional for this solo project.

```powershell
# Create and switch to a branch
git switch -c feature/track-search

# Inspect, stage, and commit changes
git status
git add <files>
git commit -m "feat(backend): add track search endpoint"

# Switch back and merge a completed branch
git switch main
git merge feature/track-search
```

The roadmap is the current planning tool. GitHub Issues can be introduced later if project complexity makes them useful.

For each functional change:

1. Understand the functionality and expected behaviour.
2. Implement the functionality.
3. Write and execute relevant tests, including important edge cases.
4. Review the results and verify that the tests are meaningful.
5. Commit the implementation once relevant tests pass.

## Documentation

- [Requirements](docs/REQUIREMENTS.md)
- [Architecture](docs/ARCHITECTURE.md)
- [Roadmap](docs/ROADMAP.md)
- [Development environment](docs/DEVELOPMENT_ENVIRONMENT.md)
- [Architecture Decision Records](docs/decisions/)
