package aoc_2026

fun main() {
    val input = readInput("input").lines()
    part1(input)
    part2(input)
}

private fun part1(input: List<String>) {
    val counts = input.groupingBy { it }
        .eachCount()
        .entries
        .sortedByDescending { it.value }

    var ans = 1
    for (i in 0..<3) {
        ans = ans * counts[i].key.toInt()
    }
    println(ans)
}

private fun part2(input: List<String>) {
    val counts = input.groupingBy { it }
        .eachCount()
        .entries
        .sortedBy { it.value }

    var ans = 1
    for (i in 0..<3) {
        ans = ans * counts[i].key.toInt()
    }
    println(ans)
}
