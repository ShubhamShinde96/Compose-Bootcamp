package com.shubham.generics

import java.io.IOException

fun main() {

    Repository.startFetch()
    getResult(result = Repository.getCurrentState())

    Repository.finishedFetch()
    getResult(result = Repository.getCurrentState())

    Repository.error()
    getResult(result = Repository.getCurrentState())

    Repository.anotherCustomFailure()
    getResult(Repository.getCurrentState())

    Repository.customFailure()
    getResult(Repository.getCurrentState())

}

fun getResult(result: Result) {
    return when(result) {
       /*Result.SUCCESS -> println("Success!")
        Result.FAILURE -> println("Failure")
        Result.ERROR -> println("Error!")
        Result.IDLE -> println("Idle")
        Result.LOADING -> println("Loading...")*/
        is Error -> println(result.exception.toString())
        is Success -> println(result.dataFetched ?: "Ensure you start the fetch function first")
        is Loading -> println("Loading")
        is NotLoading -> println("Idle")
        is Failure.AnotherCustomFailure -> println(result.anotherCustomException.toString())
        is Failure.CustomFailure -> println(result.customException.toString())
       /* else -> {
            println("N/A")
        }*/
        // As we are using abstract class, the compiler doesn't know how many subclasses it can have.
        // so adding an else branch here is necessary
        // Now as soon as we make class Result as sealed class, this else branch is no longer necessary
    }
}

object Repository {
    private var loadState: Result = NotLoading
    private var dataFetched: String? = null

    fun startFetch() {
        loadState = Loading
        dataFetched = "Data"
    }

    fun finishedFetch() {
        loadState = Success(dataFetched)
        dataFetched = null
    }

    fun error() {
        loadState = Error(exception = Exception("Exception"))
    }

    fun getCurrentState(): Result {
        return loadState
    }

    fun anotherCustomFailure() {
        loadState = Failure.AnotherCustomFailure(anotherCustomException = NullPointerException("Something went wrong!"))
    }

    fun customFailure() {
        loadState = Failure.CustomFailure(customException = IOException("Custom failure!"))
    }
}

//abstract class Result
sealed class Result

data class Success(val dataFetched: String?): Result()
data class Error(val exception: Exception?): Result()
object NotLoading: Result()
object Loading: Result()

sealed class Failure: Result() {
    data class CustomFailure(val customException: Exception): Failure()
    data class AnotherCustomFailure(val anotherCustomException: NullPointerException): Failure()
}

/*enum class Result {
    SUCCESS,
    FAILURE,
    ERROR,
    IDLE,
    LOADING
}*/
