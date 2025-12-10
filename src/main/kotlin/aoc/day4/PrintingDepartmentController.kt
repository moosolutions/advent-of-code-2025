package aoc.day4

class PrintingDepartmentController(private var board: List<String>) {

    val neighbours: Array<IntArray> = arrayOf(
        intArrayOf(-1, -1), intArrayOf(-1, 0), intArrayOf(-1, 1),
        intArrayOf(0, -1), intArrayOf(0, 1),
        intArrayOf(1, -1), intArrayOf(1, 0), intArrayOf(1, 1)
    )

    fun part1(): Int {
        var cnt = 0
        val board2D = board.map { it.toCharArray() }
        for (x in board2D.indices) {
            for (y in board2D[x].indices) {
                if (board2D[x][y] == '@') {
                    if (checkNeighbours(x, y, board2D) < 4) {
                        board2D[x][y] = 'x'
                        cnt++
                    }
                }
            }
        }
        return cnt
    }

    fun part2(): Int {
        val board2D = board.map { it.toCharArray() }
        var cnt = 0
        var accessible = true
        while (accessible) {
            accessible = false
            for (x in board2D.indices) {
                for (y in board2D[x].indices) {
                    if (board2D[x][y] == '@') {
                        if (checkNeighbours(x, y, board2D) < 4) {
                            accessible = true
                            board2D[x][y] = '.'
                            cnt++
                        }
                    }
                }
            }
        }
        return cnt
    }

    fun checkNeighbours(x: Int, y: Int, board2D: List<CharArray>): Int {
        var paperRolls = 0
        for (neighbour in neighbours) {
            val neighbourX = x + neighbour[0]
            val neighbourY = y + neighbour[1]
            if (neighbourX in board2D.indices
                && neighbourY in board2D[neighbourX].indices
                && board2D[neighbourX][neighbourY] == '@') {
                paperRolls++
            }
        }
        return paperRolls
    }

}