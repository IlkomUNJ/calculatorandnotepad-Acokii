package com.example.MyApp.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.math.*

class CalculatorViewModel : ViewModel() {

    private val _state = MutableStateFlow(CalculatorState())
    val state: StateFlow<CalculatorState> = _state.asStateFlow()
    private var operands = mutableListOf<Double>()
    private var operations = mutableListOf<String>()
    private var shouldResetDisplay: Boolean = false

    fun onAction(action: CalculatorAction) {
        when (action) {
            is CalculatorAction.Number -> enterNumber(action.number)
            is CalculatorAction.Operation -> setOperation(action.symbol)
            is CalculatorAction.Scientific -> setFunction(action.function)
            is CalculatorAction.Calculate -> performCalculation()
            is CalculatorAction.Clear -> clear()
            is CalculatorAction.Delete -> delete()
            is CalculatorAction.Decimal -> enterDecimal()
        }
    }

    private fun enterNumber(number: Int) {
        val currentDisplay = _state.value.displayValue
        if (currentDisplay == "0" && number != 0) {
            _state.update { it.copy(displayValue = number.toString()) }
//            valuable = number.toString()
        } else if (currentDisplay != "0") {
            _state.update { it.copy(displayValue = currentDisplay + number) }
//            valuable += number.toString()
        }
    }

    private fun setOperation(op: String) {
        val currentValue = _state.value.displayValue
        if (currentValue == "0") {
            return
        }
        _state.update { it.copy(displayValue = it.displayValue + op) }
        Log.i("debug operasi masuk:", _state.value.displayValue)
    }

    private fun setFunction(function: String) {
        val currentValue = _state.value.displayValue
        val appender = when (function) {
            "sin" -> "sin("
            "cos" -> "cos("
            "tan" -> "tan("
            "x!" -> "x!("
            "√" -> "√("
            "sin⁻¹" -> "sin⁻¹("
            "cos⁻¹" -> "cos⁻¹("
            "tan⁻¹" -> "tan⁻¹("
            "log" -> "log("
            "ln" -> "ln("
            "1/x" -> "1/x("
            ")" -> ")"
            "." -> "."
            else -> ""
        }
        if (currentValue == "0") {
            _state.update { it.copy(displayValue = appender) }
            Log.i("debug fungsi masuk:", _state.value.displayValue)
        } else {
            _state.update { it.copy(displayValue = currentValue + appender) }
            Log.i("debug fungsi masuk:", _state.value.displayValue)
        }
    }

    private fun filterString(input: String) {
        val appendFuncs =
            "^(1/x|x!|ln|log|sin|cos|tan|√|sin⁻¹|cos⁻¹|tan⁻¹)\\((.+)\\)$".toRegex()
        val numbers = "(\\d+)|(\\d+.\\d+)".toRegex()
        val operators = "[+\\-×÷]".toRegex()

        val temp = input.split(operators)
        Log.i("debug temp:", temp.toString())
        val tempdata = temp.mapTo(operands) { item ->
            val itemString = item.toString()
            Log.i("apa yang ada di item:", itemString)
            val matchResult = appendFuncs.find(itemString)
            Log.i("apa yang ada di matchResult", matchResult?.destructured.toString())

            (if (matchResult != null) {
                val (namaFungsi, nilaiString) = matchResult.destructured
                Log.i("debug nilaiString:", nilaiString)
                val nilaiAngka = nilaiString.toDoubleOrNull() ?: 0.0
                Log.i("debug nilaiAngka:", nilaiAngka.toString())

                when (namaFungsi.lowercase()) {
                    "1/x" -> if (nilaiAngka != 0.0) 1.0 / nilaiAngka else Double.NaN
                    "x!" -> factorial(nilaiAngka)
                    "√" -> if (nilaiAngka >= 0) sqrt(nilaiAngka) else Double.NaN
                    "sin" -> sin(Math.toRadians(nilaiAngka))
                    "cos" -> cos(Math.toRadians(nilaiAngka))
                    "tan" -> tan(Math.toRadians(nilaiAngka))
                    "sin⁻¹" -> Math.toDegrees(asin(nilaiAngka))
                    "cos⁻¹" -> Math.toDegrees(acos(nilaiAngka))
                    "tan⁻¹" -> Math.toDegrees(atan(nilaiAngka))
                    "log" -> if (nilaiAngka > 0) log10(nilaiAngka) else Double.NaN
                    "ln" -> if (nilaiAngka > 0) ln(nilaiAngka) else Double.NaN
                    else -> 0.0
                }
            } else {
                itemString.toDouble()
            })
        }
        Log.i("debug tempdata", tempdata.toString())
        operators.findAll(input).mapTo(
            operations
        ) { it.value }
        Log.i("debug operations:", operations.toString())
    }

    private fun performCalculation() {
        val currentValue = _state.value.displayValue
        Log.i("displayValue:", currentValue)
        try {
            if (currentValue.isNotEmpty()) {
                filterString(currentValue)
            } else {
                return
            }

            if (operands.size > 1 && operands.size == operations.size + 1) {
                var result = operands.first()

                for (i in operations.indices) {
                    val nextOperand = operands[i + 1]
                    val currentOperation = operations[i]

                    result = when (currentOperation) {
                        "+" -> result + nextOperand
                        "-" -> result - nextOperand
                        "×" -> result * nextOperand
                        "÷" -> if (nextOperand != 0.0) result / nextOperand else Double.NaN
                        else -> result
                    }
                }

                displayResult(result)
                operands.clear()
                operations.clear()
                shouldResetDisplay = true

            } else {
                if (operands.isNotEmpty()) {
                    displayResult(operands.first())
                    operands.clear()
                    operations.clear()
                    shouldResetDisplay = true
                }
            }
        } catch (e: Exception) {
            Log.e("debug perform", e.toString())
        }
    }

    private fun enterDecimal() {
        if (shouldResetDisplay) {
            _state.update { it.copy(displayValue = "0.") }
            shouldResetDisplay = false
            return
        }
        if (!_state.value.displayValue.contains(".")) {
            _state.update { it.copy(displayValue = _state.value.displayValue + ".") }
        }
    }

    private fun delete() {
        val currentDisplay = _state.value.displayValue
        if (currentDisplay.length > 1) {
            _state.update { it.copy(displayValue = currentDisplay.dropLast(1)) }
        } else {
            _state.update { it.copy(displayValue = "0") }
        }
    }

    private fun clear() {
        _state.value = CalculatorState()
        operands.clear()
        operations.clear()
        shouldResetDisplay = false
    }

    private fun displayResult(result: Double) {
        val resultString = if (result.isNaN() || result.isInfinite()) {
            "Error"
        } else if (result == result.toLong().toDouble()) {
            result.toLong().toString()
        } else {
            result.toString()
        }
        _state.update { it.copy(displayValue = resultString) }
    }

    private fun factorial(n: Double): Double {
        if (n < 0 || n != floor(n)) return Double.NaN
        if (n == 0.0) return 1.0
        var result = 1.0
        for (i in 1..n.toInt()) {
            result *= i
        }
        return result
    }
}