package aoc.day3

class JoltageController(private var banks: List<String>) {

    fun part1(): Int
    {
        var totalJoltage = 0

        for (bank in banks) {
            var batteryOne = "0"
            var batteryPos = 0
            for (pos in 0..bank.length - 2) {
                if (bank[pos].toString() > batteryOne) {
                    batteryOne = bank[pos].toString()
                    batteryPos = pos
                }
            }
            var batteryTwo = "0"
            for (pos in batteryPos + 1..<bank.length) {
                if (bank[pos].toString() > batteryTwo) batteryTwo = bank[pos].toString()
            }
            println("Joltage from bank is $batteryOne and $batteryTwo with a total joltage of " + "$batteryOne$batteryTwo".toInt())
            totalJoltage += "$batteryOne$batteryTwo".toInt()
        }

        return totalJoltage
    }

    fun findBiggest12DigitNumbers(): List<Long> {
        return banks.map { line ->
            val result = StringBuilder()
            var currentIdx = 0
            var needed = 12

            while (needed > 0) {
                // Suche die größte Ziffer im Bereich von currentIdx bis (Länge - benötigte Anzahl)
                val searchLimit = line.length - needed
                var maxDigit = '/' // Kleiner als '0'
                var maxDigitIdx = -1

                for (i in currentIdx..searchLimit) {
                    if (line[i] > maxDigit) {
                        maxDigit = line[i]
                        maxDigitIdx = i
                        if (maxDigit == '9') break // Optimierung: 9 ist das Maximum
                    }
                }

                result.append(maxDigit)
                currentIdx = maxDigitIdx + 1
                needed--
            }
            result.toString().toLong()
        }
    }

    fun part2(): Long
    {
        return findBiggest12DigitNumbers().sum()
    }

}