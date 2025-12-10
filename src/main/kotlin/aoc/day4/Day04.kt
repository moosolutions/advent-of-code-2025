package aoc.day4

import aoc.readInput

fun main() {

    val controller = PrintingDepartmentController(readInput("main/kotlin/resources/Day04.input"))
    println("How many rolls of paper can be accessed by a forklift? "
            + controller.part1())

    println("How many rolls of paper in total can be removed by the Elves and their forklifts? "
            + controller.part2())

}