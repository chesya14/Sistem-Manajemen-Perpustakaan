package org.example.com.polman.oop.diagram2code

class Librarian(id: String, name: String, val staffCode: String) : Person(id, name) {

    init {
        require(staffCode.isNotBlank()) { "staffCode tidak boleh kosong" }
    }

    override fun showInfo(): String {
        return "Librarian ID: $id | Name: $name | StaffCode: $staffCode"
    }

    override fun calculateFee(daysLate: Int): Double = 0.0
}
