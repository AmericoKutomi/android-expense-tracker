package com.example.androidtest

// The function calculateTotal is reused in the application
//   It receives the list of expenses and calculate the
//   sum of amount field.
fun calculateTotal(expenses: List<Expense>): Double {
    // it.amount substitutes a lambda function
    //   where it represents each expense in expenses
    //   and sumOf is a Kotlin list method
    return expenses.sumOf { it.amount }
}