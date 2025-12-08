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

    @Test
    fun `Using password method 0x434C49434B, what is the password to open the door?`() {
        val secretEntrance = SecretEntrance(readInput("test/kotlin/resources/Day01Part2.input"))
        Assert.assertEquals(33, secretEntrance.getCorrectPassword())
    }

}