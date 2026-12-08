fun main() {
    val field = "roygbv"

    val cache = mutableMapOf<Pair<Char, Char>, Int>()
    fun cost(from: Char, to: Char): Int {
        val s = field.repeat(2)
        return cache.getOrPut(Pair(from, to)) {
            val l = s.indexOf(from)
            val r = s.indexOf(to, l + 1)
            return r - l
        }
    }

    fun part1(input: List<String>): Int {
        val program = input[0]

        var ans = 0
        var curr = 'r'
        program.forEach {
            ans += cost(curr, it)
            curr = it
        }
        return ans
    }

    fun part2(input: List<String>): Int {
        val program = input[0]
        val freq = mutableMapOf<Char, Int>()
        program.forEach { freq[it] = (freq[it] ?: 0) + 1 }

        var ans = 0
        var curr = 'r'
        repeat(program.length) {
            val next = field.filter { (freq[it] ?: 0) > 0 }.maxBy { cost(curr, it) }
            freq[next] = freq[next]!! - 1
            ans += cost(curr, next)
            curr = next
        }

        return ans
    }

    // Test if implementation meets criteria from the description, like:
    check(part1(listOf("r")) == 6)
    check(part1(listOf("obbvb")) == 16)
    check(part1(listOf("roygbv")) == 11)
    check(part1(listOf("vbgyor")) == 30)
    check(part1(listOf("vvvvvv")) == 35)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day02")
    part1(input).println()

    check(part2(listOf("rybryb")) == 32)
    check(part2(listOf("vrvbvg")) == 33)
    check(part2(listOf("groovyyoyo")) == 55)
    check(part2(listOf("roygbvroygbvroygbv")) == 103)

    part2(input).println()
}
