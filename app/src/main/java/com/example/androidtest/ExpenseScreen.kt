package com.example.androidtest

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.androidtest.ui.theme.AndroidTestTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// ExpenseEntryScreen is a composable function responsible
//   to build the expenses entry
@Composable
fun ExpenseEntryScreen(
    name: String,
    expenses: List<Expense>,    // the list of expenses; comes from navigation
    onAddExpense: (Expense) -> Unit,  // callback that comunicates a new expense to the navigation
    onViewExpenses: () -> Unit,  // callback that asks for a list view
    modifier: Modifier = Modifier
) {
    // state for the description
    var description by remember {
        mutableStateOf("")
    }

    // state for the amount
    var amount by remember {
        mutableStateOf("")
    }

    // message for validation errors
    var errorMessage by remember {
        mutableStateOf("")
    }

    // calculateTotal is declared in ExpenseManager.kt
    val total = calculateTotal(expenses)

    // Column represents the content of the screen
    Column(
        modifier = modifier
            .statusBarsPadding()  // it gives space to the Android top panel
            .fillMaxWidth()
            .verticalScroll(rememberScrollState()) // it allows to scroll vertically
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Expense Tracker",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Expense description",
            fontWeight = FontWeight.Medium
        )

        // TextField are interactive components where the user can type
        //   onValueChange updates description
        TextField(
            modifier = Modifier.fillMaxWidth(),
            value = description,
            onValueChange = { description = it }
        )

        Text(
            text = "Expense amount",
            fontWeight = FontWeight.Medium
        )

        TextField(
            modifier = Modifier.fillMaxWidth(),
            value = amount,
            onValueChange = { amount = it }
        )

        Button(
            onClick = {
                val numericAmount = amount.toDoubleOrNull()

                // when is a Kotlin command for switch
                //  The purpose here is to do the validation
                when {
                    // the description should not be empty
                    description.isBlank() -> {
                        errorMessage = "Please enter a description."
                    }

                    // the amount should be a valid double value
                    //  numericAmount was created to check it
                    numericAmount == null -> {
                        errorMessage = "Please enter a valid amount."
                    }

                    // if the amount is valid, it needs to be
                    //   greater than zero
                    numericAmount <= 0 -> {
                        errorMessage = "Amount must be greater than zero."
                    }

                    else -> {
                        // if none of the previous conditions is met
                        //   the expense is validated and
                        //   an Expense object is created
                        val newExpense = Expense(
                            description = description.trim(),
                            amount = numericAmount
                        )

                        // the new Expense object is added by
                        //   using the callback function onAddExpense
                        onAddExpense(newExpense)

                        // the fields are cleaned for the new entry
                        description = ""
                        amount = ""
                        errorMessage = ""
                    }
                }
            }

        ) {
            // This is the label for the button Add Expense
            Text("Add Expense")
        }

        Button(
            onClick = {
                onViewExpenses()  // it calls the callback function
            }
        ) {
            Text("View Expenses")
        }

        // The error messages appear if they are not empty
        if (errorMessage.isNotEmpty()) {
            Text(
                text = errorMessage,
                color = androidx.compose.ui.graphics.Color.Red
            )
        }

        // This is the bottom part of the screen with a list of expenses
        Text(text = "Registered Expenses:")

        expenses.forEach { expense ->
            Text("${expense.description} - $${"%.2f".format(expense.amount)}")
        }

        Text(
            "Total: $${"%.2f".format(total)}",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

    }
}

// @Preview allows to see the interface on Android Studio
@Preview(showBackground = true)
@Composable
fun ExpenseEntryScreenPreview() {
    AndroidTestTheme {
        ExpenseEntryScreen(
            name = "Android",
            expenses = emptyList(),
            onAddExpense = {},
            onViewExpenses = {}
        )
    }
}