package com.example.multiapp.presentation.calculator

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import java.util.Stack

class CalculatorViewModel : ViewModel() {

    private val _display = MutableLiveData<String>("")
    val display: LiveData<String> = _display

    fun onButtonClicked(char: Char) {
        _display.value = _display.value + char
    }

    fun onClearClicked() {
        _display.value = ""
    }

    fun onEqualsClicked() {
        try {
            val result = evaluateExpression(_display.value ?: "")
            _display.value = result.toString()
        } catch (e: Exception) {
            _display.value = "Error"
        }
    }

    private fun evaluateExpression(expression: String): Double {
        val numbers = Stack<Double>()
        val ops = Stack<Char>()

        var i = 0
        while (i < expression.length) {
            when (val char = expression[i]) {
                in '0'..'9' -> {
                    val sb = StringBuilder()
                    while (i < expression.length && (expression[i] in '0'..'9' || expression[i] == '.')) {
                        sb.append(expression[i])
                        i++
                    }
                    numbers.push(sb.toString().toDouble())
                    i-- // Decrement to not skip the next character
                }
                in "+-*/" -> {
                    while (ops.isNotEmpty() && hasPrecedence(char, ops.peek())) {
                        numbers.push(applyOp(ops.pop(), numbers.pop(), numbers.pop()))
                    }
                    ops.push(char)
                }
            }
            i++
        }

        while (ops.isNotEmpty()) {
            numbers.push(applyOp(ops.pop(), numbers.pop(), numbers.pop()))
        }

        return numbers.pop()
    }

    private fun hasPrecedence(op1: Char, op2: Char): Boolean {
        return !((op1 == '*' || op1 == '/') && (op2 == '+' || op2 == '-'))
    }

    private fun applyOp(op: Char, a: Double, b: Double): Double {
        return when (op) {
            '+' -> a + b
            '-' -> a - b
            '*' -> a * b
            '/' -> if (b == 0.0) throw UnsupportedOperationException("Cannot divide by zero") else a / b
            else -> throw IllegalArgumentException("Unknown operator")
        }
    }
}