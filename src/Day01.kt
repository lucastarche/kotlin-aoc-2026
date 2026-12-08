fun main() {
    fun getFreq(input: List<String>): List<Pair<Int, Int>> {
        val freq: MutableMap<Int, Int> = mutableMapOf()
        input.map { it.toInt() }.forEach { freq[it] = (freq[it] ?: 0) + 1 }
        return freq.entries.map { Pair(it.key, it.value) }
    }

    fun part1(input: List<String>): Int {
        val mostFrequent = getFreq(input).sortedByDescending { it.second }.map { it.first }
        return mostFrequent.take(3).fold(1) { acc, x -> acc * x }
    }

    fun part2(input: List<String>): Int {
        val leastFrequent = getFreq(input).sortedBy { it.second }.map { it.first }
        return leastFrequent.take(3).fold(1) { acc, x -> acc * x }
    }

    // Test if implementation meets criteria from the description, like:
    // check(part1(listOf("Day01")) == 1)

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day01_test")
    check(part1(testInput) == 186276)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
