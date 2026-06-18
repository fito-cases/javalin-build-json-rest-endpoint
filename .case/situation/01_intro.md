**Ticket FITO-204 — Add a users lookup endpoint**

**Reporter:** Platform team
**Priority:** Medium

Our internal admin tool needs to fetch a user by id over HTTP. Please add a
`GET /users/{id}` endpoint to the users service that returns the user as JSON.

**Acceptance**

- `GET /users/1` returns `200` with `{"id":1,"name":"Ada"}` and `Content-Type: application/json`.
- An unknown id returns `404`.

The service skeleton and a test suite describing the behavior are already in the repo.
