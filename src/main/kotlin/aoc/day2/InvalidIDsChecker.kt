package aoc.day2

import aoc.InclusiveRange
import aoc.checkEquals

class InvalidIDsChecker(private var ids: List<String>) {

    fun parse(input: List<String>): List<InclusiveRange<Long>> {
        checkEquals(1, input.size)
        return input[0].split(',')
            .map {
                val boundaries = it.split('-')
                checkEquals(2, boundaries.size)
                Pair(boundaries[0], boundaries[1])
            }.map { (start, end) ->
                InclusiveRange(start.toLong(), end.toLong())
            }
    }

    fun part1(): Long {
        val ranges = parse(ids)
        var total = 0L

        for (range in ranges) {
            var i = range.x
            while (range.contains(i)) {
                val str = i.toString()
                if (str.length % 2 != 0) {
                    var nextStr = "1"
                    repeat(str.length) {
                        nextStr += "0"
                    }
                    i = nextStr.toLong()
                } else {
                    val subStr = str.take(str.length/2)
                    val halfNum = subStr.toLong()
                    val fullNum = (subStr + subStr).toLong()
                    if (range.contains(fullNum)) {
                        total += fullNum
                    }
                    val nextHalf = (halfNum+1).toString()
                    i = (nextHalf + nextHalf).toLong()
                }
            }
        }

        return total
    }

    fun hasRepeats(num: Long): Boolean {
        val numStr = num.toString()
        for(d in 1..numStr.length/2) {
            if (numStr.length % d == 0) {
                val subStr = numStr.take(d)
                var repeatedStr = ""
                repeat(numStr.length/d) {
                    repeatedStr += subStr
                }
                if (repeatedStr == numStr) return true
            }
        }

        return false
    }

    fun part2(): Long {
        val ranges = parse(ids)
        var total = 0L

        for(range in ranges) {
            for (i in range.x..range.y) {
                if (hasRepeats(i)) {
                    total += i
                }
            }
        }

        return total
    }

}