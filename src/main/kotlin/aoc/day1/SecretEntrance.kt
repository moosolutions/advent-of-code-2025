package aoc.day1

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
            val isZero = index == 0

            if (value[0] == 'L') {
                countZeros += (rotation / 100)
                index -= rotation
                if (index < 0 && !isZero) countZeros++
            } else {
                index += rotation
                if (index > 100) countZeros += (index / 100)
            }

            index = Math.floorMod(index, 100)
            if (index == 0) countZeros++
        }
        return countZeros
    }

    fun IntArray.at(index: Int): Int {
        return if (index < 0) this[this.size + index] else this[index]
    }
}