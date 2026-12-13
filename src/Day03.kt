import java.io.File

class Day03 {
}fun main() {

    fun findNearestTreeInRow(row: List<Char>, startingIndex: Int): Int {
        if(startingIndex >= row.size) return -1
        return row.subList(startingIndex, row.size).indexOfFirst { it == '#'}
    }

    fun part1(input: List<String>): Int {
        val trees = input.map{
            it.toCharArray()
        }

        val squaresList = mutableListOf<List<Pair<Int,Int>>>()

        var squares = 0
        trees.forEachIndexed{rowIndex, row ->
            row.forEachIndexed { colIndex, element ->
                if(element == '.') {
                    return@forEachIndexed
                }

                println("Found tree at $rowIndex, $colIndex")

                var startingIndex = colIndex + 1
                do {
                    var nearestTreeInRow = findNearestTreeInRow(row.toList(), startingIndex)
                    if(nearestTreeInRow == -1) {
                        println("Found no tree")
                        startingIndex = -1
                    } else {
                        println("Nearest tree in column: ${nearestTreeInRow}; ${trees[rowIndex][nearestTreeInRow]}")
                        // Diagonally down tree, and down tree exist
                        nearestTreeInRow += startingIndex
                        println("Real nearest tree index $nearestTreeInRow")
                        val delta = nearestTreeInRow - colIndex
                        try {
                            println("\t[${rowIndex + delta}][${nearestTreeInRow}]")
                            println("\t[${rowIndex + delta}][${colIndex}]")
                            if (
                                trees[rowIndex + delta][nearestTreeInRow] == '#' &&
                                trees[rowIndex + delta][colIndex] == '#'
                            ) {
                                println("Incrementing")
                                squaresList.add(listOf(
                                    Pair(rowIndex, colIndex),
                                    Pair(rowIndex, nearestTreeInRow),
                                    Pair(rowIndex + delta, nearestTreeInRow),
                                    Pair(rowIndex + delta, colIndex)
                                ))
                                squares++
                            }
                            print("Moving starting index from $startingIndex")
                            startingIndex = nearestTreeInRow + 1
                            println(" to $startingIndex")
                        } catch (e: IndexOutOfBoundsException) {
                            startingIndex = -1
                        }
                    }
                } while(startingIndex != -1)
            }
        }

        File("output.txt").bufferedWriter().use {writer ->
            squaresList.forEach {
                for(r in 0 ..< input.size) {
                    for(c in 0 ..< input[r].length) {
                        if(it.contains(Pair(r,c)))
                            writer.write("#")
                        else
                            writer.write(".")
                    }
                    writer.newLine()
                }
                writer.newLine()

            }
        }

        return squares
    }

    fun part2(input: List<String>): Int {
        val trees = input.map{
            it.toCharArray()
        }

        val squaresList = mutableListOf<List<Pair<Int,Int>>>()

        var squares = 0
        trees.forEachIndexed{rowIndex, row ->
            row.forEachIndexed { colIndex, element ->
                if(element == '.') {
                    return@forEachIndexed
                }

//                println("Found tree at $rowIndex, $colIndex")

                for(i in rowIndex ..< trees.size) {
                    val rowDelta = i - rowIndex
                    var startingIndex = colIndex + 1
                    val currentRow = trees[i]
                    do {
                        var nearestTreeInRow = findNearestTreeInRow(currentRow.toList(), startingIndex)
                        if(nearestTreeInRow == -1) {
//                            println("Found no tree at row $i")
                            startingIndex = -1
                        } else {
//                            println("Nearest tree in row: ${i}, column: ${nearestTreeInRow}; ${trees[i][nearestTreeInRow + startingIndex]}")
                            nearestTreeInRow += startingIndex
//                            println("Real nearest tree index $nearestTreeInRow")

                            val colDelta = nearestTreeInRow - colIndex
                            val originalDelta = colDelta + rowDelta

                            val bRow = i
                            val bCol = nearestTreeInRow

                            try {
                                // Search for point D in Square ABCD
                                val dRow = bRow + colDelta
                                val dCol = bCol - rowDelta

                                // Search for point C in Square ABCD
                                val cRow = dRow - rowDelta
                                val cCol = dCol - colDelta

//                                println("\t[${dRow}][${dCol}]")
//                                println("\t[${cRow}][${cCol}]")
                                if (
                                    trees[dRow][dCol] == '#' &&
                                    trees[cRow][cCol] == '#'
                                ) {
//                                    println("Incrementing")
                                    squaresList.add(listOf(
                                        Pair(rowIndex, colIndex),
                                        Pair(bRow, bCol),
                                        Pair(dRow, dCol),
                                        Pair(cRow, cCol)
                                    ))
                                    squares++
                                }
//                                print("Moving starting index from $startingIndex")
                                startingIndex = nearestTreeInRow + 1
//                                println(" to $startingIndex")
                            } catch (e: IndexOutOfBoundsException) {
                                startingIndex = -1
                            }
                        }
                    } while(startingIndex != -1)
                }
            }
        }

        File("output_2.txt").bufferedWriter().use {writer ->
            squaresList.forEach {
                for(r in 0 ..< input.size) {
                    for(c in 0 ..< input[r].length) {
                        if(it.contains(Pair(r,c)))
                            writer.write("#")
                        else
                            writer.write(".")
                    }
                    writer.newLine()
                }
                writer.newLine()

            }
        }

        return squares
    }

    val testInput = readInput("Day03_test")
    val input = readInput("Day03")

//    part1(testInput).println()
    part2(input).println()
}
