package org.example

import org.example.com.ferrell.adventofcode.day1.DustyShed
import org.example.com.ferrell.adventofcode.day2.FulminatingFarmland
import java.io.File

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    print("Reading from input file...")
    val dustyShed = DustyShed()
    dustyShed.getContainerIds(File("src/test/resources/AdventDay1Input.txt"))
    val top3Containers: List<Int> = dustyShed.getTop3Containers()
    print("The value of the top 3 containerIDs are...\n")
    for(i in top3Containers.indices) {
        println(top3Containers[i].toString())
    }
    val bottom3Containers: List<Int> = dustyShed.getBottom3Containers()
    print("The value of the bottom 3 containerIDs are...\n")
    for(i in bottom3Containers.indices) {
        println(bottom3Containers[i].toString())
    }
    println("The value of the product of the top 3 containers is " + dustyShed.getTop3ContainerProduct().toString())
    println("The value of the product of the bottom 3 containers is " + dustyShed.getProductOfBottom3Containers().toString())

    println("")
    println("Advent Of Code Day 2.")
    println("The total distance of the robot is...")
    val instructionsFile = File("src/main/resources/FulminatingFarmlandRobotInstructions.txt")
    val robotString = FulminatingFarmland.getRobotString(instructionsFile)
    println(FulminatingFarmland.getDistance(robotString))
    println("")
    println("The greatest distance of the robot is...")
    println(FulminatingFarmland.getDistance(FulminatingFarmland.getGreatestDistanceString(robotString)))
}