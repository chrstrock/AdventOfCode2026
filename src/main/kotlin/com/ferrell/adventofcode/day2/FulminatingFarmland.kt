package org.example.com.ferrell.adventofcode.day2

import java.io.File

class FulminatingFarmland(expected: Int, actual: Any) {

    companion object {
        fun getDistance(testInstructions: String): Int {
            var distance = 0;
            var currentPositionChar = 'r'
            for (i in testInstructions.indices) {
                //get value of next waystation
                distance += findDistanceBetweenChars(testInstructions[i], currentPositionChar)
                currentPositionChar = testInstructions[i]
            }
            return distance
        }

        private fun findDistanceBetweenChars(ch: Char, currentPositionChar: Char): Int {
            val robotPattern = "roygbv"
            var distance = 0;
            if (robotPattern.indexOf(ch) < robotPattern.indexOf(currentPositionChar)) {
                distance = robotPattern.length - robotPattern.indexOf(currentPositionChar) +
                        robotPattern.indexOf(ch)
            } else if (robotPattern.indexOf(ch) == robotPattern.indexOf(currentPositionChar)) {
                distance = 6
            } else if (robotPattern.indexOf(ch) > robotPattern.indexOf(currentPositionChar)) {
                distance = robotPattern.indexOf(ch) - robotPattern.indexOf(currentPositionChar)
            }
            return distance
        }

        fun getRobotString(robotInstructionsFile: File): String {
            return robotInstructionsFile.readLines().joinToString("\n")
        }

        fun getGreatestDistanceString(robotString: String): String {
            val sortPattern = "rvbgyo"

            //sort according to pattern
            val order = sortPattern.withIndex().associate { (i, c) -> c to i}
            return robotString.toList()
                .sortedBy { order[it] ?: Int.MAX_VALUE}
                .joinToString("")
        }
    }
}
