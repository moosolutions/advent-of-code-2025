package aoc.day1

import kotlin.math.abs
import kotlin.math.roundToInt
import kotlin.time.Duration.Companion.nanoseconds

class SecretEntrance(private var rotations: List<String>) {

    fun getCountOfZeros(): Int
    {
        var countZeros = 0
        var index = 50
        rotations.forEach {
            value ->
                if (value[0] == 'L') {
                    val rotation = value.drop(1).toInt()
                    index -= rotation
                } else {
                    val rotation = value.drop(1).toInt()
                    index += rotation
                }
                index = Math.floorMod(index, 100)
                if (index == 0) countZeros++
        }
        return countZeros
    }

    fun getCorrectPassword(): Int
    {
        var countZeros = 0
        var index = 50
        rotations.forEach {
                value ->
            val rotation = value.drop(1).toInt()
            val newPosition = index - rotation

            if (value[0] == 'L') {
                countZeros += if (index != 0) {
                    (if (newPosition <= 0) 1 else 0) + abs(newPosition) / 100
                } else {
                    abs(newPosition) / 100
                }

                index -= rotation
            } else {
                index += rotation
                countZeros += index / 100
            }

            index = Math.floorMod(index, 100)
        }
        return countZeros
    }

    fun IntArray.at(index: Int): Int {
        return if (index < 0) this[this.size + index] else this[index]
    }
}