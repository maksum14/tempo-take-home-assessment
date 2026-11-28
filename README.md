# Tempo — Take-Home Assessment

Original assignment files are in [`assignment/`](assignment).

## Task 1 — Hierarchy.filter()

Code: [`src/main/kotlin/Hierarchy.kt`](src/main/kotlin/Hierarchy.kt), tests: [`src/test/kotlin/FilterTest.kt`](src/test/kotlin/FilterTest.kt).

One pass from left to right. If a node passes, it goes to the result with the same depth.
If it fails, its whole subtree is skipped (all following nodes that are deeper than it).

O(n) time, assumes the input is a valid hierarchy and the predicate has no side effects.

## Task 2 — SimpleCache review

Comments are inline in [`assignment/SimpleCache.md`](assignment/SimpleCache.md), marked with `// REVIEW`.

## Running

JDK 17+ (tested with JDK 25).

```bash
./gradlew test
```
