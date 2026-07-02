package com.example.composable_calculator

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class CalculatorState {
    // This will hold the entire expression string shown to the user (e.g., "3+3")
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

        // Prevent adding multiple operators consecutively
        val lastChar = displayValue.lastOrNull()?.toString()
        if (lastChar in listOf("+", "-", "*", "/")) {
            // Replace the last operator with the new one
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
        // Basic parser to evaluate the sequential expression (e.g., "3+3" or "10-2*5")
        val tokens = parseExpression(displayValue)
        if (tokens.isEmpty()) return

        try {
            val result = evaluateTokens(tokens)
            // Format result to remove trailing .0 if it's a whole number
            displayValue = if (result % 1 == 0.0) result.toInt().toString() else result.toString()
            isCalculated = true
        } catch (e: Exception) {
            displayValue = "Error"
            isCalculated = true
        }
    }

    // Splits string into numbers and operators safely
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

    // Evaluates math operations linearly left-to-right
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