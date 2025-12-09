package aoc.day3

import aoc.readInput

fun main()
{
    val input = readInput("main/kotlin/resources/Day03.input")
    val controller = JoltageController(input)
    println("What is the total output joltage? "
            + controller.part1()
    )

    println("What is the new total output joltage? "
            + controller.part2()
    )
}