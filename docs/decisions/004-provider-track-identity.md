# ADR-004: Provider Tracks as Independently Rateable Catalogue Entries

- **Status:** Accepted
- **Date:** 2026-12-01
- **Decision owners:** MusicBoxd project

## Context

Music catalogue providers can contain multiple tracks that represent versions of the same song, such as acoustic, live, remastered, and studio versions.

MusicBoxd must define the identity of a catalogue entry so that ratings have an unambiguous target.

## Decision

Each Spotify provider track will be represented as an independent MusicBoxd catalogue entry and can be rated independently.

MusicBoxd will not merge, deduplicate, or otherwise treat different Spotify provider tracks as the same catalogue entry in the MVP.

Ratings will reference the internal MusicBoxd track ID associated with the specific Spotify provider track.

## Consequences

### Positive

- A rating always applies to a specific provider track.
- Different versions of the same song can receive independent ratings.
- The MVP avoids implementing recording-level matching or deduplication.

### Negative / Trade-offs

- Community ratings are not combined across different versions of the same song.
- Search results may include multiple independently rateable versions of a song.

## Reassessment Conditions

This decision may be revisited if MusicBoxd introduces a recording-level catalogue model or requirements to combine ratings across provider tracks.
