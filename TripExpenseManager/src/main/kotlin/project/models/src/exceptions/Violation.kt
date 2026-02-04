package org.example.project.models.src.exceptions

class Violation(
    val message: String,
) {
    public fun of(message: String): Violation {
        return Violation(message = message)
    }
}