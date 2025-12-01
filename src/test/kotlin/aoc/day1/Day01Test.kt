package aoc.day1

import org.junit.Assert
import org.junit.Test
import readInput

class Day01Test {

    @Test
    fun `What's the actual password to open the door?`() {
        val secretEntrance = SecretEntrance(readInput("test/kotlin/resources/Day01.input"))
        Assert.assertEquals(3, secretEntrance.getCountOfZeros())
    }

//    @Test
//    fun `What is the real sum of all of the calibration values?`() {
//        val secretEntrance = SecretEntrance(readInput("test/kotlin/resources/Day01Part2.input"))
//        Assert.assertEquals(281, secretEntrance.realCalibrationValuesSum())
//    }

}