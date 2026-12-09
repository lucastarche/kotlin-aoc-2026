import java.util.LinkedList
import java.util.Queue

interface Button {
    fun apply(x: Int): Int
}

class AppendButton(val y: Int) : Button {
    override fun apply(x: Int) = x * 10 + y
}

class MultiplyButton(val y: Int) : Button {
    override fun apply(x: Int) = x * y
}

class DivideButton(val y: Int) : Button {
    override fun apply(x: Int) = x / y
}

class OctalButton() : Button {
    override fun apply(x: Int): Int {
        val s = buildString {
            var it = x
            if (x == 0) append(0)
            while (it > 0) {
                append(it % 8)
                it /= 8
            }
        }

        return s.reversed().toInt()
    }
}

class ConvertButton(val from: Int, val to: Int) : Button {
    override fun apply(x: Int): Int {
        val s = x.toString().map { if (it == from.digitToChar()) to else it }.joinToString("")
        return s.toInt()
    }
}

fun getButton(s: String): Button {
    val s = s.removeSurrounding("[", "]")

    if (s == "oct") return OctalButton()
    if (s == "bksp") return DivideButton(10)
    if (s[0] == '*') return MultiplyButton(s.substring(1).toInt())
    if (s[0] == '/') return DivideButton(s.substring(1).toInt())

    if (s.contains("->")) {
        val seq = s.split("->")
        return ConvertButton(seq[0].toInt(), seq[1].toInt())
    } else {
        return AppendButton(s.toInt())
    }
}

fun main() {
    fun part1(input: List<String>): Int {
        val buttons = input[0].split(" ").map { getButton(it) }.toList()

        val ans = mutableSetOf<Int>()
        for (b1 in buttons) {
            for (b2 in buttons) {
                for (b3 in buttons) {
                    ans.add(b3.apply(b2.apply(b1.apply(0))))
                }
            }
        }
        return ans.sum()
    }

    fun part2(input: List<String>): Int {
        val lim = 10000

        val buttons = input[0].split(" ").map { getButton(it) }.toList()
        val ans = mutableSetOf<Int>()

        val q: Queue<Int> = LinkedList()
        q.add(0)

        while (!q.isEmpty()) {
            val u = q.remove()
            for (b in buttons) {
                val v = b.apply(u)
                if (v < lim && ans.add(v)) q.add(v)
            }
        }

        return ans.sum()
    }

    check(ConvertButton(1, 2).apply(1) == 2)
    check(ConvertButton(1, 2).apply(112233) == 222233)
    check(OctalButton().apply(123) == 173)
    check(OctalButton().apply(173) == 255)

    check(part1(listOf("[9] [*9] [/2] [1->9] [oct] [bksp]")) == 4268)

    val input = readInput("Day05")
    part1(input).println()

    check(part2(listOf("[9] [*9] [/2] [1->9] [oct] [bksp]")) == 35332647)
    part2(input).println()
}
