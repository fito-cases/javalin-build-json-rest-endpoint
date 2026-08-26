## Overview

A Javalin service skeleton is in place; implement the `GET /users/{id}` endpoint so it returns the requested user as JSON and responds with `404` for an unknown id.

## What you'll practice

- Applying the standard recipe for serving a JSON REST endpoint: register the route at creation time, bind a path-parameter endpoint, validate the parameter, and serialize with `ctx.json`.
- Using the Javalin `Context` read side (`pathParamAsClass`) and write side (`json` / `status`) to fulfill the exchange.

## Getting started

Open the case on its starter branch, run `./gradlew test`, and read the failing tests. Implement the `getUser` handler in `App.kt` so the suite passes, then open a pull request.