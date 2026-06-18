## Why this solution

The endpoint follows the standard Javalin recipe for serving JSON: the route is registered at
creation time on `config.routes`, the id is read and validated with `ctx.pathParamAsClass`, the
user is looked up, and the result is serialized with `ctx.json` — which stages the body and sets
`Content-Type: application/json`. An unknown id throws `NotFoundResponse`, which Javalin maps to a 404.

## What the student should have noticed

The tests pin three things: a `200` with `application/json` for a known id, the serialized fields,
and a `404` for an unknown id. `ctx.json` covers the content type for free; the 404 needs an explicit
`NotFoundResponse` (or `ctx.status(404)`).

## Common mistakes

- Building the JSON by hand with `ctx.result`, which leaves `Content-Type` at `text/plain`.
- Using `pathParam().toInt()`, which turns a non-integer id into a 500 instead of a clean 400;
  `pathParamAsClass(...).get()` produces the 400 automatically.
- Returning an empty `200` for an unknown id instead of a `404`.

## Assessment guidance

Full marks when the endpoint returns the user as `application/json`, returns `404` on a miss, and
reads the id through `pathParamAsClass` so a non-integer id is a 400. A bare `ctx.json` without
validation still passes the tests (they use integer ids) and earns "achieved".
