package aoc.day2

import aoc.readInput
import org.junit.Assert
import org.junit.Test

class Day02Test {

    @Test
    fun `What do you get if you add up all of the invalid IDs?`()
    {
        val checker = InvalidIDsChecker(readInput("test/kotlin/resources/Day02.input"))
        val total = checker.part1()
        Assert.assertEquals(1227775554, total)
    }

    @Test
    fun `What do you get if you add up all of the invalid IDs using these new rules?`()
    {
        val checker = InvalidIDsChecker(readInput("test/kotlin/resources/Day02.input"))
        val total = checker.part2()
        Assert.assertEquals(4174379265, total)
    }
}