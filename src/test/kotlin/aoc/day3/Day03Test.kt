package aoc.day3

import aoc.readInput
import org.junit.Assert
import org.junit.Test

class Day03Test {

    @Test
    fun `what is the total output joltage?`()
    {
        val controller = JoltageController(readInput("test/kotlin/resources/Day03.input"))
        val total = controller.part1()

        Assert.assertEquals(357, total)
    }

    @Test
    fun `What is the new total output joltage?`()
    {
        val controller = JoltageController(readInput("test/kotlin/resources/Day03.input"))
        val total = controller.part2()

        Assert.assertEquals(3121910778619, total)
    }

}