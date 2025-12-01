package aoc.day1

import kotlin.time.Duration.Companion.nanoseconds

class SecretEntrance(private var rotations: List<String>) {

    fun getCountOfZeros(): Int
    {
        var countZeros = 0
        val numbers = IntArray(100) { it }
        var index = 50
        rotations.forEach {
            value -> if (value[0] == 'L') {
                        val rotation = value.drop(1).toInt()
                        index -= rotation
                        if (rotation > 100) {
                            index += (rotation / 100) * 100
                        }
                        if (index == numbers.size) index = 0
                        if (index > numbers.size) index -= numbers.size

                        if (numbers.at(index) == 0) {
                            countZeros++
                            index = numbers.getCorrectIndex(index)
                        }
                    } else {
                        val rotation = value.drop(1).toInt()
                        index += rotation
                        if (rotation > 100) {
                            index -= (rotation / 100) * 100
                        }
                        if (index == numbers.size) index = 0
                        if (index > numbers.size) index -= numbers.size
                        if (numbers.at(index) == 0) {
                            countZeros++
                            index = numbers.getCorrectIndex(index)
                        }
                    }
        }
        return countZeros
    }

    fun realCalibrationValuesSum(): Int
    {
        val digits = listOf("one", "two", "three", "four", "five", "six", "seven", "eight", "nine")

        rotations = rotations.map { it ->
            digits.foldIndexed(it) { idx, acc, curr -> acc.replace(curr, curr.first().toString() + (idx + 1).toString() + curr.last())
            }
        }

        return getCountOfZeros();
    }

    fun IntArray.at(index: Int): Int {
        return if (index < 0) this[this.size + index] else this[index]
    }

    fun IntArray.getCorrectIndex(value: Int): Int {
        return if (value < 0) this.size + value else value
    }

}