# ADR-005: Session-Based Authentication for the MVP

- **Status:** Accepted
- **Date:** 2026-12-02
- **Decision owners:** MusicBoxd project

## Context

MusicBoxd needs authentication for personal ratings and rating modifications while keeping catalogue browsing and community ratings public.

The MVP is a browser-based Angular application with a Spring Boot backend. The authentication approach should be secure, understandable, and appropriate for a small modular monolith.

## Decision

MusicBoxd will use Spring Security with server-side sessions.

Session cookies will be HttpOnly and secure. State-changing operations will use appropriate CSRF protection.

## Consequences

### Positive

- Session state remains controlled by the backend.
- HttpOnly cookies do not expose session tokens to browser JavaScript.
- Spring Security provides the required authentication and authorization support within the selected backend stack.

### Trade-offs

- Frontend requests that change state must participate in the CSRF protection mechanism.
- Session and cookie configuration must be reviewed when deployment configuration is introduced.

## Reassessment Conditions

This decision may be revisited if MusicBoxd introduces clients or deployment requirements that make server-side sessions unsuitable.
