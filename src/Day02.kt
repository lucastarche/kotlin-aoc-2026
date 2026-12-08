fun main() {
    val field: Sequence<Char> = sequence {
        while (true) {
            yieldAll("oygbvr".iterator())
        }
    }

    fun part1(input: List<String>): Int {
        val program = input[0]
        val iter = field.iterator()
        var ans = 0

        program.forEach { ch ->
            while (iter.next() != ch) {
                ans += 1
            }
            ans += 1
        }

        return ans
    }

    fun part2(input: List<String>): Int {
        return input.size
    }

    // Test if implementation meets criteria from the description, like:
    check(part1(listOf("r")) == 6)
    check(part1(listOf("obbvb")) == 16)
    check(part1(listOf("roygbv")) == 11)
    check(part1(listOf("vbgyor")) == 30)
    check(part1(listOf("vvvvvv")) == 35)

    // Or read a large test input from the `src/Day01_test.txt` file:
    // val testInput = readInput("Day01_test")
    // check(part1(testInput) == 186276)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day02")
    part1(input).println()
    // part2(input).println()
}
