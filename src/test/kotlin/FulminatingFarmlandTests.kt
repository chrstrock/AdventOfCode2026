import org.example.com.ferrell.adventofcode.day2.FulminatingFarmland
import org.junit.jupiter.api.Test
import java.io.File
import kotlin.test.assertEquals

class FulminatingFarmlandTests {

    val testInstructions = "obbvb"
    @Test
    fun readRobotProgramTest() {
        assertEquals(16, FulminatingFarmland.getDistance(testInstructions))
    }

    @Test
    fun roygbvTest(){
        assertEquals(11, FulminatingFarmland.getDistance("roygbv"))
    }

    @Test
    fun vbgyorTest(){
        assertEquals(30, FulminatingFarmland.getDistance("vbgyor"))
    }

    @Test
    fun vvvvvvTest(){
        assertEquals(35, FulminatingFarmland.getDistance("vvvvvv"))
    }

    @Test
    fun getRobotInstructionsStringFromFileTest(){
        val robotInstructionsFile = File("src/test/resources/testRobot.txt")
        val robotInstructions = FulminatingFarmland.getRobotString(robotInstructionsFile)
        assertEquals("roygbv", robotInstructions)
    }

    @Test
    fun sortRobotStringTest(){
        val testRobotString = "rybryb"
        val greatestDistanceRobotString = FulminatingFarmland.getGreatestDistanceString(testRobotString)
        assertEquals("rrbbyy", greatestDistanceRobotString)
        assertEquals(32, FulminatingFarmland.getDistance(greatestDistanceRobotString))
    }

    @Test
    fun sortRobotStringvrvbvg() {
        val testRobotString = "vrvbvg"
        val greatestDistanceRobotString = FulminatingFarmland.getGreatestDistanceString(testRobotString)
        assertEquals("rvvvbg", greatestDistanceRobotString)
        assertEquals(33, FulminatingFarmland.getDistance(greatestDistanceRobotString))
    }

    @Test
    fun sortRobotStringgroovyyoyo() {
        val testRobotString = "groovyyoyo"
        val greatestDistanceRobotString = FulminatingFarmland.getGreatestDistanceString(testRobotString)
        assertEquals("rvgyyyoooo", greatestDistanceRobotString)
        assertEquals(55, FulminatingFarmland.getDistance(greatestDistanceRobotString))
    }

    @Test
    fun sortRobotStringroygbvroygbvroygbv() {
        val testRobotString = "roygbvroygbvroygbv"
        val greatestDistanceRobotString = FulminatingFarmland.getGreatestDistanceString(testRobotString)
        assertEquals("rrrvvvbbbgggyyyooo", greatestDistanceRobotString)
        assertEquals(103, FulminatingFarmland.getDistance(greatestDistanceRobotString))
    }
}