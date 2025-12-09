package aoc.day2

import aoc.readInput

/*
--- Day 1: Trebuchet ---
 */
fun main() {
    val input = readInput("main/kotlin/resources/Day02.input")
    val checker = InvalidIDsChecker(input)
    println("What do you get if you add up all of the invalid IDs? "
            + checker.part1())

    println("Using password method 0x434C49434B, what is the password to open the door? "
            + checker.part2())
}