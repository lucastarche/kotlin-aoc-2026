fun List<List<Boolean>>.at(p: Pair<Int, Int>): Boolean {
    if (p.first < 0 || p.second < 0 || p.first >= this.size || p.second >= this[0].size) {
        return false
    }
    return this[p.first][p.second]
}

operator fun Pair<Int, Int>.plus(another: Pair<Int, Int>): Pair<Int, Int> {
    return Pair(this.first + another.first, this.second + another.second)
}

fun main() {
    fun getGrid(input: List<String>): List<List<Boolean>> {
        return input.map { s -> s.map { it == '#' } }
    }

    fun check(grid: List<List<Boolean>>, p: Pair<Int, Int>, v1: Pair<Int, Int>, v2: Pair<Int, Int>): Boolean {
        return grid.at(p) && grid.at(p + v1) && grid.at(p + v2) && grid.at(p + v1 + v2)
    }

    fun part1(input: List<String>): Int {
        val grid = getGrid(input)
        val n = grid.size
        val m = grid[0].size

        var ans = 0
        for (x in 0 until n) {
            for (y in 0 until m) {
                for (len in 1..n) {
                    if (check(grid, x to y, len to 0, 0 to len)) {
                        ans += 1
                    }
                }
            }
        }

        return ans
    }

    fun part2(input: List<String>): Int {
        val grid = getGrid(input)
        val n = grid.size
        val m = grid[0].size

        var ans = 0
        for (x in 0 until n) {
            for (y in 0 until m) {
                for (dx in 1..n) {
                    for (dy in 0..m) {
                        if (check(grid, x to y, dx to dy, (-dy) to dx)) ans += 1
                    }
                }
            }
        }

        return ans
    }

    check(part1(readInput("Day03_test1")) == 5)
    check(part1(readInput("Day03_test2")) == 30)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day03")
    part1(input).println()

    check(part2(readInput("Day03_test1")) == 6)
    check(part2(readInput("Day03_test3")) == 6)
    check(part2(readInput("Day03_test4")) == 5)
    check(part2(readInput("Day03_test5")) == 196)

    part2(input).println()
}
