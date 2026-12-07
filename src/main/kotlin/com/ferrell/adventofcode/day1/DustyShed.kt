package org.example.com.ferrell.adventofcode.day1

import java.io.File

class DustyShed {

    lateinit var containerIds: List<Int>

    fun getContainerIds(containerInput: File) {
        containerIds = containerInput.readLines().map { it.toInt() }.toList()
    }

    fun getTop3Containers() : List<Int> {
        return containerIds.groupingBy { it }.eachCount().entries
            .sortedByDescending { it.value }.take(3).map {it.key}.toList()
    }

    fun getTop3ContainerProduct(): Int {
        var product = 1
        val top3Containers = getTop3Containers()
        for (i in top3Containers.indices) {
            product *= top3Containers[i]
        }
        return product

    }

    fun getBottom3Containers(): List<Int> {
        return containerIds.groupingBy { it }.eachCount().entries
            .sortedBy { it.value }.take(3).map {it.key}.toList()
    }

    fun getProductOfBottom3Containers(): Int {
        var product = 1
        val bottom3Containers = getBottom3Containers()
        for (i in bottom3Containers.indices) {
            product *= bottom3Containers[i]
        }
        return product
    }



}