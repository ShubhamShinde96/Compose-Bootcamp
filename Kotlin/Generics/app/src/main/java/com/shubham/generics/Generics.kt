package com.shubham.generics

fun main() {

    val listOfItems = listOf("Rafael", "Gina", "George", "James")
    val listOfNumbers = listOf(35, 46, 63, 93, 48)
    val finder = Finder(listOfNumbers)
    finder.findItem(element = 35) {
        println("Found $it")
    }
}

/*class Finder(private val list: List<String>) {

    fun findItem(element: String, foundItem: (element: String?) -> Unit) {
        val itemFoundList = list.filter {
            it == element
        }

        if (itemFoundList.isNullOrEmpty()) foundItem(null) else foundItem(itemFoundList.first())
    }
}*/

// Now making this class generic so it will not be limited to string type

class Finder<T>(private val list: List<T>) {

    fun findItem(element: T, foundItem: (element: T?) -> Unit) {
        val itemFoundList = list.filter {
            it == element
        }

        if (itemFoundList.isNullOrEmpty()) foundItem(null) else foundItem(itemFoundList.first())
    }
}
