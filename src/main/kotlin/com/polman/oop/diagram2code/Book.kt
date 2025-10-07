package org.example.com.polman.oop.diagram2code

import java.time.Year

class Book(
    val id: String,
    val title: String,
    val author: String,
    val year: Int,
    val totalCount: Int
) : Loanable {

    private var availableCount: Int = totalCount

    init {
        require(id.isNotBlank()) { "id cannot be blank" }
        require(title.isNotBlank()) { "title cannot be blank" }
        require(author.isNotBlank()) { "author cannot be blank" }

        val currentYear = Year.now().value
        require(year in 1500..currentYear) { "year is not valid" }
        require(totalCount >= 0) { "count cannot be negative" }
    }

    fun inStock(): Boolean = availableCount > 0

    fun available(): Int = availableCount

    override fun loan(to: Member): Boolean {
        if (!inStock()) return false
        availableCount--
        return true
    }

    fun returnOne() {
        if (availableCount >= totalCount) {
            throw IllegalArgumentException("Cannot return: over-capacity")
        }
        availableCount++
    }

    fun info(): String {
        return "Book[$id - $title by $author ($year) stock=$availableCount/$totalCount]"
    }
}