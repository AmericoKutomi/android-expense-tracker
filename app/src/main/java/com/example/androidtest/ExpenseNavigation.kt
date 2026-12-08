package com.example.androidtest

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.launch

// ExpenseNavigation receives the Repository created in MainActivity
//   It is responsible to integrate the interface, the expenses state,
//     the async operations and the Repository.
@Composable
fun ExpenseNavigation(repository: ExpenseRepository) {

    // Creates the controller to navigate across the screens
    val navController = rememberNavController()

    // Responsible for async routines which are suspended by
    //   the Repository
    val coroutineScope = rememberCoroutineScope()

    // It keeps the expenses used by the application
    //   When the list changes, all parts of interface
    //     which depends on it are recomposed.
    var expenses by remember {
        mutableStateOf(listOf<Expense>())
    }

    // This operation loads the expenses from the database
    LaunchedEffect(Unit) {
        expenses = repository.getAllExpenses()
    }

    // NavHost defines all available screens and the main route
    NavHost(
        navController = navController,
        startDestination = "entry",
    ) {

        // entry route: to record expenses
        composable("entry") {
            ExpenseEntryScreen(
                name = "User",
                expenses = expenses,
                // onAddExpense is a callback that receives the new expense,
                //   executes insertExpense, retrieves the data from the database,
                //   and updates the expenses state.
                onAddExpense = { newExpense ->
                    coroutineScope.launch {
                        repository.insertExpense(newExpense)
                        expenses = repository.getAllExpenses()
                    }
                },
                onViewExpenses = {
                    navController.navigate("list")
                }
            )
        }

        // route list: to show all expenses
        composable("list") {
            ExpenseListScreen(
                expenses = expenses,
                onBack = {
                    navController.popBackStack()
                },
                // onDeleteExpense is a callback the deletes one
                //   expense by its id, and updates the list
                //   of expenses after the deletion.
                onDeleteExpense = { expense ->
                    coroutineScope.launch {
                        repository.deleteExpense(expense.id)
                        expenses = repository.getAllExpenses()
                    }
                },
                // onEditExpense is a callback that navigates
                //   edit route, forwarding the expense id.
                onEditExpense = { expense ->
                    navController.navigate("edit/${expense.id}")
                }
            )
        }

        // route edit: to update on expense
        composable("edit/{expenseId}") { backStackEntry ->

            // it gets the expense Id
            val expenseId = backStackEntry.arguments
                ?.getString("expenseId")?.toIntOrNull()

            // it locates the expense by its id
            val selectedExpense = expenses.find {
                it.id == expenseId
            }

            if (selectedExpense != null) { // if the expense is found
                // opens ExpenseEditScreen with selectedExpense
                //   and the onSave operation which is performed
                //   when one expense is confirmed to be updated
                ExpenseEditScreen(
                    expense = selectedExpense,
                    onSave = { updatedExpense ->
                        coroutineScope.launch {
                            repository.updateExpense(updatedExpense)
                            expenses = repository.getAllExpenses()
                            navController.popBackStack()
                        }
                    },
                    onCancel = {
                        navController.popBackStack()
                    }
                )
            }
        }

    }
}