package com.example.androidtest

import org.junit.Assert.assertEquals
import org.junit.Test

class ExpenseManagerTest {

    @Test
    fun calculateTotal_emptyList_returnsZero() {
        val expenses = emptyList<Expense>()

        val total = calculateTotal(expenses)

        assertEquals(0.0, total, 0.001)
    }

    @Test
    fun calculateTotal_singleExpense_returnsAmount() {
        val expenses = listOf(
            Expense("Groceries", 100.0)
        )

        val total = calculateTotal(expenses)

        assertEquals(100.0, total, 0.001)
    }

    @Test
    fun calculateTotal_multipleExpenses_returnsSum() {
        val expenses = listOf(
            Expense("Groceries", 100.0),
            Expense("Gas", 50.0)
        )

        val total = calculateTotal(expenses)

        assertEquals(150.0, total, 0.001)
    }
}