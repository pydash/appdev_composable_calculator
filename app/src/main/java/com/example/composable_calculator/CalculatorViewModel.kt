package com.example.composable_calculator

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class CalculatorState {
    var displayValue by mutableStateOf("0")
    private var isCalculated = false

    fun onDigitPressed(digit: String) {
        if (displayValue == "0" || isCalculated) {
            displayValue = digit
            isCalculated = false
        } else {
            displayValue += digit
        }
    }

    fun onOperatorPressed(operator: String) {
        if (isCalculated) {
            isCalculated = false
        }

        val lastChar = displayValue.lastOrNull()?.toString()
        if (lastChar in listOf("+", "-", "*", "/")) {
            displayValue = displayValue.dropLast(1) + operator
        } else {
            displayValue += operator
        }
    }

    fun onClearPressed() {
        displayValue = "0"
        isCalculated = false
    }

    fun onCalculatePressed() {
        val tokens = parseExpression(displayValue)
        if (tokens.isEmpty()) return

        try {
            val result = evaluateTokens(tokens)
            displayValue = if (result % 1 == 0.0) result.toInt().toString() else result.toString()
            isCalculated = true
        } catch (e: Exception) {
            displayValue = "Error"
            isCalculated = true
        }
    }

    private fun parseExpression(expr: String): List<String> {
        val result = mutableListOf<String>()
        var numberAccumulator = ""

        for (char in expr) {
            if (char in listOf('+', '-', '*', '/')) {
                if (numberAccumulator.isNotEmpty()) {
                    result.add(numberAccumulator)
                    numberAccumulator = ""
                }
                result.add(char.toString())
            } else {
                numberAccumulator += char
            }
        }
        if (numberAccumulator.isNotEmpty()) {
            result.add(numberAccumulator)
        }
        return result
    }

    private fun evaluateTokens(tokens: List<String>): Double {
        if (tokens.isEmpty()) return 0.0

        var total = tokens[0].toDoubleOrNull() ?: return 0.0
        var i = 1

        while (i < tokens.size) {
            val operator = tokens[i]
            val nextNumber = tokens.getOrNull(i + 1)?.toDoubleOrNull() ?: return total

            total = when (operator) {
                "+" -> total + nextNumber
                "-" -> total - nextNumber
                "*" -> total * nextNumber
                "/" -> {
                    if (nextNumber == 0.0) throw ArithmeticException("Divide by zero")
                    total / nextNumber
                }
                else -> total
            }
            i += 2
        }
        return total
    }
}