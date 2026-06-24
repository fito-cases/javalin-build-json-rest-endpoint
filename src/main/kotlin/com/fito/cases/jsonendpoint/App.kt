package com.fito.cases.jsonendpoint

import io.javalin.Javalin
import io.javalin.http.Context

/** The resource the endpoint returns. With the default Jackson mapper it serializes as-is. */
data class User(val id: Int, val name: String)

/** The data the service exposes. */
private val users = mapOf(1 to "Ada", 2 to "Linus", 3 to "Grace")

/**
 * Handler for `GET /users/{id}`.
 *
 * TODO: implement this endpoint. Read and validate the `{id}` path parameter, look the user
 * up in [users], respond with the [User] as JSON, and return 404 when the id is unknown.
 * The tests in `AppTest` describe the expected behavior.
 */
fun getUser(ctx: Context) {
    val id = ctx.pathParam("id").toIntOrNull()
    if (id == null) {
        ctx.status(400).json(mapOf("error" to "invalid id"))
        return
    }
    val name = users[id]
    if (name == null) {
        ctx.status(404).json(mapOf("error" to "user not found"))
        return
    }
    ctx.json(User(id, name))
}

/** Builds the (unstarted) Javalin app so tests can drive it without binding a port. */
fun createApp(): Javalin =
    Javalin.create { config ->
        config.routes.get("/users/{id}", ::getUser)
    }

fun main() {
    createApp().start(7070)
}
