package main

import jdk.dynalink.Operation
import kotlin.system.exitProcess

val help = "=====".trimIndent()

fun main(){
    while (true){
        println(help)

        val input = readLine() ?: continue
        if (input == "exit") exitProcess(0)

        val inputLists = input.split(" ")
        val result = calculate(inputLists)

        if(result == null){
            println("Input is empty")
        }else{
            println("$input = $result")
        }
    }
}

private fun calculate(inputList: List<String>): Int? {
    if(inputList.size != 3) return  null

    val left = inputList[0].toInt()
    val operator = Operation.valueOf(inputList[1])
    val right = inputList[2].toInt()

    return when (operator) {
        Operation.ADD -> left + right
        Operation.MINUS -> left - right
        Operation.MULTI -> left * right
        Operation.DIVI -> left / right
    }
}

enum class Operation(val value: String){
    ADD("+"),
    MINUS("-"),
    MULTI("*"),
    DIVI("/"),
}