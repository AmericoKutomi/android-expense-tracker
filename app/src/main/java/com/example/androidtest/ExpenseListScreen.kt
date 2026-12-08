package com.example.androidtest

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// This is the screen that shows the list of all expenses
//   It allows the Edit and Delete operations.
//   It does not perform the operations directly to the database,
//     it uses the callback functions do ask for them.
@Composable
fun ExpenseListScreen(
    expenses: List<Expense>,
    onBack: () -> Unit,   // this is a callback to go back to the Entry screen
    onDeleteExpense: (Expense) -> Unit, // callback to ask for a deletion
    onEditExpense: (Expense) -> Unit  // callback to ask for an update
) {
    // Column organizes the content in a vertical list of expenses
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Expense List")

        // forEach will work on each element of expenses
        expenses.forEach { expense ->
            // Row represents a new line on a table
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("${expense.description} - $${"%.2f".format(expense.amount)}")

                // The button for Edit
                Button(
                    onClick = {
                        onEditExpense(expense)  // callback function
                    }
                ) {
                    Text("Edit")
                }

                // The button for Delete
                Button(
                    onClick = {
                        onDeleteExpense(expense)  // callback function
                        // the operation will be done in ExpenseNavigation
                        // by using Repository there.
                    }
                ) {
                    Text("Delete")
                }
            }
        }

        Text(
            // calculateTotal is declared in ExpenseManager.kt
            "Total: $${"%.2f".format(calculateTotal(expenses))}",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Button(
            onClick = {
                onBack()  // callback function to go back to the entry screen
            }
        ) {
            Text("Back to Entry")
        }
    }

}