# Build a JSON REST endpoint with Javalin

A Fito **implementation** case. A Javalin 7 service skeleton is in place; implement the
`GET /users/{id}` endpoint so it returns the requested user as JSON (and `404` for an unknown id).

The learning artifacts live in [`.case/`](.case/). Prefer opening the case in the Fito TUI over
reading ahead:

```
pi run /fito-case-open <case-uuid>
```

## Layout

- `.case/` — the Fito case definition (situation, task, rubric, competencies, solution notes)
- `src/main/kotlin/com/fito/cases/jsonendpoint/App.kt` — the Javalin app skeleton (implement here)
- `src/test/kotlin/com/fito/cases/jsonendpoint/AppTest.kt` — tests describing the expected behavior

## Branches

- `v1.0.0` — the starter state students fork (the handler is a stub; tests fail)
- `case/solution-v1.0.0` — the reference solution

## Run the tests

```
./gradlew test
```
