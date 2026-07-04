package main

import kotlin.system.exitProcess

fun main(){
    while(true){
        println("======")

        var input = readLine()
        if(input == null) continue

        if(input == "exit") exitProcess(0)

        var inputList = input.split(" ")
        var result = calculate(inputList)

        if(result == null){
            println("Input is empty")
            continue
        }else{
            println("$input = ${result}")
        }
    }
}

fun calculate(input: List<String>) : Int? {
    if(input.size != 3){
        return null
    }

    var left = input.get(0).toInt()
    var operator = input.get(1)
    var right = input.get(2).toInt()

    when(operator){
        "+" -> return left + right
        "-" -> return left - right
        "*" -> return left * right
        "/" -> return left / right
        else -> return null
    }
}