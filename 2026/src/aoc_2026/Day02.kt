package aoc_2026

fun main() {
    val input = readInput("input")
    part1(input)
    part2(input)
}

private fun part1(input: String) {
    val pattern = "roygbv"
    var pos = 0

    for (command in input) {
        do {
            pos ++
        } while (pattern[pos % pattern.length] != command)
    }

    println(pos)
}

private fun part2(input: String) {
    val pattern = "roygbv"
    val options = input.groupingBy { it }.eachCount().toMutableMap()
    var pos = 0

    for (command in input) {
        val distances = mutableMapOf<Char, Int>()

        for ((color, count) in options) {
            if (count == 0) {
                continue
            }

            var distance = 0
            do {
                distance++
            } while (pattern[(pos + distance) % pattern.length] != color)

            distances[color] = distance
        }

        val (color, distance) = distances.maxBy { it.value }
        pos += distance
        options[color] = options.getValue(color) - 1
    }

    println(pos)
}