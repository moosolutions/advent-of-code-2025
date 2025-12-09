package aoc.day1

import aoc.readInput

/*
--- Day 1: Trebuchet ---
 */
fun main() {
    val input = readInput("main/kotlin/resources/Day01.input")
    val secretEntrance = SecretEntrance(input)
    val sum = secretEntrance.getCountOfZeros()
    println("What's the actual password to open the door? "
            + sum)

    println("Using password method 0x434C49434B, what is the password to open the door? "
            + secretEntrance.getCorrectPassword())
}
