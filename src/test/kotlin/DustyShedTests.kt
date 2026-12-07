import org.example.com.ferrell.adventofcode.day1.DustyShed
import org.junit.jupiter.api.Test
import java.io.File
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs

class DustyShedTests {

    @Test
    fun getFileContentsReturnsListOfIntegers() {
        val dustyShed = DustyShed()
        val containerInput = File("src/test/resources/AdventDay1Input.txt")
        dustyShed.getContainerIds(containerInput)
        assertIs<List<Int>>(dustyShed.containerIds)
    }

    @Test
    fun containerIdsIsNotEmtpy() {
        val dustyShed = DustyShed()
        val containerInput = File("src/test/resources/AdventDay1Input.txt")
        dustyShed.getContainerIds(containerInput)
        assertFalse(dustyShed.containerIds.isEmpty())
    }

    @Test
    fun getTop3ShouldReturn3Numbers() {
        val dustyShed = DustyShed()
        val containerInput = File("src/test/resources/AdventDay1Input.txt")
        dustyShed.getContainerIds(containerInput)
        val top3Containers = dustyShed.getTop3Containers()
        assertEquals(3, top3Containers.size)
    }

    @Test
    fun getTop3OfTestListShouldReturn765743(){
        val dustyShed = DustyShed()
        val containerInput = File("src/test/resources/ContainerTestList.txt")
        dustyShed.getContainerIds(containerInput)
        val top3Containers = dustyShed.getTop3Containers()
        assertEquals(listOf(57,43, 76), top3Containers)
    }

    @Test
    fun testProductOfTop3Containers() {
        val dustyShed = DustyShed()
        val containerInput = File("src/test/resources/ContainerTestList.txt")
        dustyShed.getContainerIds(containerInput)
        assertEquals(186276, dustyShed.getTop3ContainerProduct())
    }

    @Test
    fun testGetBottom3Containers() {
        val dustyShed = DustyShed()
        val containerInput = File("src/test/resources/ContainerTestList.txt")
        dustyShed.getContainerIds(containerInput)
        assertEquals(listOf(55, 45, 78), dustyShed.getBottom3Containers())
    }

    @Test
    fun testProductOfBottom3Containers() {
        val dustyShed = DustyShed()
        val containerInput = File("src/test/resources/ContainerTestList.txt")
        dustyShed.getContainerIds(containerInput)
        assertEquals(193050, dustyShed.getProductOfBottom3Containers())
    }
}