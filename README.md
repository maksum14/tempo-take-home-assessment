# Tempo — Take-Home Assessment

The original assignment files, unchanged, are in [`assignment/`](assignment):

1. **Hierarchy** — [`assignment/Hierarchy.kt`](assignment/Hierarchy.kt):
   implement `Hierarchy.filter()` and add test cases.
2. **SimpleCache** — [`assignment/SimpleCache.md`](assignment/SimpleCache.md):
   review a cache implementation for a highly concurrent application.
   Review comments are inline in that file, marked with `// REVIEW`.

The Hierarchy code is also split into a Gradle project, ready to work on:

- `src/main/kotlin/Hierarchy.kt`
- `src/test/kotlin/FilterTest.kt`

## Running locally

Requirements: JDK 25 (Gradle 9.7). Gradle itself is downloaded by the wrapper.

```bash
./gradlew test
```
