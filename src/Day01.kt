fun main() {
    fun part1(input: List<String>): Int {
        val counts = input
            .map {it.toInt() }
            .groupBy { it }
            .mapValues { it.value.size }
            .toList()
            .sortedBy {(_, value) -> value }
            .reversed()
            .subList(0, 3)

        return counts.map { it.first }.reduce { id, acc -> id * acc}
    }

    fun part2(input: List<String>): Int {
        val counts = input
            .map {it.toInt() }
            .groupBy { it }
            .mapValues { it.value.size }
            .toList()
            .sortedBy {(_, value) -> value }
            .subList(0, 3)

        return counts.map { it.first }.reduce { id, acc -> id * acc}
    }

    val testInput = readInput("Day01_test")
    val input = readInput("Day01")

    part1(input).println()
    part2(input).println()
}
