package aoc.day1

import readInput

/*
--- Day 1: Trebuchet ---
 */
fun main() {
    val input = readInput("main/kotlin/resources/Day01.input")
    val secretEntrance = SecretEntrance(input)
    val sum = secretEntrance.getCountOfZeros()
    println("What's the actual password to open the door? "
            + sum)

//    println("What is the real sum of all of the calibration values? "
//            + secretEntrance.realCalibrationValuesSum())
}
