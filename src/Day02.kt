class Day02 {
}fun main() {
    val WAYPOINT_MAP = mapOf('r' to 0, 'o' to 1, 'y' to 2, 'g' to 3, 'b' to 4, 'v' to 5)

    fun printPosition(positionNum: Int) {
        println(WAYPOINT_MAP.entries.associate {(k,v) -> v to k}.get(positionNum))
    }

    fun getKeyFromVal(positionNum: Int): Char {
        return WAYPOINT_MAP.entries.associate {(k,v) -> v to k}.getOrDefault(positionNum,'r')
    }

    fun part1(input: List<String>): Int {
        val inputString = input.first()
        var position = WAYPOINT_MAP.getOrDefault('r', 0)

//        printPosition(position)

        return inputString.map {c ->
            val newPosition = WAYPOINT_MAP.getOrDefault(c, 0)
            var hop = newPosition - position
            if(hop <= 0)
                hop = hop + 6
            position = newPosition
//            printPosition(newPosition)
            hop
        }.sum()
    }

    fun getFurthestDistance(positionChar: Char, colorMap: MutableMap<Char, Int>): Char {
        val position = WAYPOINT_MAP.getOrDefault(positionChar, 0)
        var finalPosition = 'r'
        var foundNewPosition = false
        var attempts = 0

        do {
            val newPosition = (position + attempts) % WAYPOINT_MAP.size
            val newPositionChar = getKeyFromVal(newPosition)
            val remainingNumbers = colorMap.getOrDefault(newPositionChar, 0)

            if(remainingNumbers > 0) {
                foundNewPosition = true
                colorMap[newPositionChar] = colorMap.getOrDefault(newPositionChar, 0) - 1
                finalPosition = newPositionChar
            }
            attempts++
        } while(!foundNewPosition)

        return finalPosition
    }

    fun part2(input: List<String>): Int {
        val inputString = input.first()
        val colorMap = inputString.groupingBy { it }.eachCount().toMutableMap()
        println("\t$colorMap")
        var currentPosition = 'r'

        return inputString.map{ c ->
            val oldPosition = currentPosition
            currentPosition = getFurthestDistance(currentPosition, colorMap)
            var hop = WAYPOINT_MAP.getOrDefault(oldPosition, 0) - WAYPOINT_MAP.getOrDefault(currentPosition, 0)
            if(hop <= 0)
                hop = hop + 6

            println("$oldPosition -> $currentPosition : $hop")
            println("\t$colorMap")
            hop
        }.sum()
    }

    val testInput = readInput("Day02_test")
    val input = readInput("Day02")

    part1(input).println()
    part2(input).println()
}
