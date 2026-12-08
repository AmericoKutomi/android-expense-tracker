
package com.example.androidtest

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// This is the screen used to update an existing expense
@Composable
fun ExpenseEditScreen(
    expense: Expense,   // the expense that will be edited
    onSave: (Expense) -> Unit, // callback to save the edited expense
    onCancel: () -> Unit  // callback to cancel the edition
) {
    // the description is a state, and it starts with the expense description
    //   if expense.id is changed, the field is initialized with the
    //     description of the other expense.
    var description by remember(expense.id) {
        mutableStateOf(expense.description)
    }

    // the amount is a state, and it behaves as the expense description
    var amount by remember(expense.id) {
        mutableStateOf(expense.amount.toString())
    }

    // Column represents the content of the screen
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Edit Expense")

        TextField(
            modifier = Modifier.fillMaxWidth(), // it occupies the screen width
            value = description,
            // when changed, the state is changed
            onValueChange = { description = it },
            label = { Text("Expense description") }
        )

        TextField(
            modifier = Modifier.fillMaxWidth(),
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Expense amount") }
        )

        // The Save Changes button
        Button(
            onClick = {
                // it starts with the validation
                val numericAmount = amount.toDoubleOrNull()

                if (description.isNotBlank() &&
                    numericAmount != null &&
                    numericAmount > 0
                ) {
                    // if valid, onSave callback function is called.
                    onSave(
                        // create a new instance of the expense, keeping the original id
                        expense.copy(
                            description = description.trim(),
                            amount = numericAmount
                        )
                        // the operation itself is performed in ExpenseNavigation by
                        //   using Repository there.
                    )
                }
            }
        ) {
            Text("Save Changes")
        }

        // Cancel button which calls the callback function
        //   The onCancel callback function redirects to the Entry screen
        Button(onClick = onCancel) {
            Text("Cancel")
        }
    }
}
