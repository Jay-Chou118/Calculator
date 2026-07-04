package main

import kotlin.system.exitProcess

/**
 * 运算枚举，绑定运算符，提供工具方法匹配符号
 */
enum class Operation(val symbol: String) {
    ADD("+"),
    MINUS("-"),
    MULTI("*"),
    DIVI("/");

    companion object {
        // 根据运算符字符串获取对应枚举，无匹配返回null
        fun fromSymbol(sym: String): Operation? {
            return values().firstOrNull { it.symbol == sym }
        }
    }
}

/**
 * 计算器V2 面向对象封装类
 * 职责：输入解析、运算计算、交互输出、异常处理
 */
class CalculatorV2 {
    private val helpText = """
        ====================
        简易计算器使用说明
        输入格式：数字 运算符 数字（空格分隔）
        支持运算符：+ - * /
        输入 exit 退出程序
        ====================
    """.trimIndent()

    /**
     * 启动计算器主交互循环
     */
    fun start() {
        while (true) {
            printHelp()
            val input = readLine() ?: continue

            // 退出指令判断
            if (input.trim() == "exit") {
                println("计算器已退出")
                exitProcess(0)
            }

            val result = handleInput(input)
            println(result)
            println()
        }
    }

    /**
     * 打印帮助提示
     */
    private fun printHelp() {
        println(helpText)
        print("请输入计算表达式：")
    }

    /**
     * 处理单行输入，统一返回打印文本
     */
    private fun handleInput(input: String): String {
        val parts = input.trim().split(" ").filter { it.isNotBlank() }

        // 参数数量校验，必须 数字 符号 数字 三段
        if (parts.size != 3) {
            return "输入格式错误！请输入【数字 运算符 数字】，空格分隔"
        }

        val (leftStr, opStr, rightStr) = parts
        val op = Operation.fromSymbol(opStr) ?: return "不支持的运算符：$opStr，仅支持 + - * /"

        return try {
            val left = leftStr.toInt()
            val right = rightStr.toInt()
            val computeRes = compute(left, op, right)
            "$input = $computeRes"
        } catch (e: NumberFormatException) {
            "数字解析失败，请输入合法整数"
        } catch (e: ArithmeticException) {
            "计算错误：${e.message}"
        } catch (e: Exception) {
            "未知错误：${e.message}"
        }
    }

    /**
     * 核心计算逻辑，纯运算无IO
     */
    private fun compute(left: Int, op: Operation, right: Int): Int {
        return when (op) {
            Operation.ADD -> left + right
            Operation.MINUS -> left - right
            Operation.MULTI -> left * right
            Operation.DIVI -> {
                if (right == 0) throw ArithmeticException("除数不能为0")
                left / right
            }
        }
    }
}

fun main() {
    // 实例化计算器并启动
    val calculator = CalculatorV2()
    calculator.start()
}