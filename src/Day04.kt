fun main() {
    fun solve(s: String): Int {
        for (len in 1 until s.length) {
            var valid = true
            for (i in 0 until len) {
                var curr = s[i]
                for (j in i until s.length step len) {
                    if (curr == '?') curr = s[j]
                    if (s[j] != '?' && curr != s[j]) valid = false
                }
            }
            if (valid) return len
        }
        return s.length
    }

    fun part1(input: List<String>): Int {
        return input.sumOf { solve(it) }
    }

    fun part2(input: List<String>): Int {
        return solve(input.joinToString(separator = "") { it })
    }

    check(part1(listOf("rgbrgbrgbr")) == 3)
    check(part1(listOf("o??v???y")) == 5)
    check(part1(listOf("??bg?v??")) == 4)
    check(part1(listOf("??b?????")) == 1)
    check(part1(listOf("???")) == 1)
    check(part1(listOf("?rv")) == 2)
    check(part1(listOf("rgbovy?")) == 6)
    check(part1(listOf("g??bb")) == 5)
    check(part1(listOf("rg")) == 2)

    val input = readInput("Day04")
    part1(input).println()
    part2(input).println()
}
