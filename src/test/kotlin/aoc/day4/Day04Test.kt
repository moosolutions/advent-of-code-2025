package aoc.day4

import aoc.readInput
import org.junit.Assert
import org.junit.Test

class Day04Test {

    @Test
    fun `How many rolls of paper can be accessed by a forklift?`()
    {
        val controller = PrintingDepartmentController(
            readInput("test/kotlin/resources/Day04.input"))
        val paperRolls = controller.part1()

        Assert.assertEquals(13, paperRolls)
    }

    @Test
    fun `How many rolls of paper in total can be removed by the Elves and their forklifts?`()
    {
        val controller = PrintingDepartmentController(
            readInput("test/kotlin/resources/Day04.input"))
        Assert.assertEquals(43, controller.part2())
    }
}