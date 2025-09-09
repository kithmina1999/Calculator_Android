package com.example.composecalculator

sealed class CalculaterOperation(val symbol: String){
    object Add: CalculaterOperation("+")
    object Substract: CalculaterOperation("-")
    object Multiply: CalculaterOperation("x")
    object Divide: CalculaterOperation("/")

}
