package org.example.com.polman.oop.diagram2code

abstract class Person(
    val id: String,
    name: String
) {
    var name: String = name
        set(value) {
            val trimmed = value.trim()
            require(trimmed.isNotEmpty()) { "name cannot be blank" }
            require(trimmed.length >= 2) { "name must be at least 2 characters" }
            field = trimmed
        }

    init {
        require(id.isNotBlank()) { "id cannot be blank" }
        require(name.trim().isNotEmpty()) { "name cannot be blank" }
        this.name = name.trim()
    }

    abstract fun showInfo(): String
    abstract fun calculateFee(daysLate: Int): Double
}