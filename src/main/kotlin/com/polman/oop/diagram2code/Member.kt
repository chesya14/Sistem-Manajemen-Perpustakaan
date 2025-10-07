package org.example.com.polman.oop.diagram2code

class Member(id: String, name: String, val level: MemberLevel) : Person(id, name) {

    override fun showInfo(): String {
        return "Member ID: $id | Name: $name | Level: $level"
    }

    override fun calculateFee(daysLate: Int): Double {
        val rate = when (level) {
            MemberLevel.REGULAR -> 2000.0
            MemberLevel.GOLD -> 1500.0
            MemberLevel.PLATINUM -> 1000.0
        }
        return daysLate * rate
    }
}
