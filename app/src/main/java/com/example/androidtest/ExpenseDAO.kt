package com.example.androidtest

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

// DAO (Data Access Object) defines the access operations to the data

// ExpenseDao is an interface to implement operations with
//   expense data class
@Dao  // this line identifies this interface as DAO of Room
interface ExpenseDao {

    // Inserts a new expense
    @Insert
    suspend fun insertExpense(expense: Expense)
    // suspend works like async and await operation

    // Updates an existing expense
    @Update
    suspend fun updateExpense(expense: Expense)

    // List all expenses
    @Query("SELECT * FROM Expense")
    suspend fun getAllExpenses(): List<Expense>

    // Delete all expenses
    @Query("DELETE FROM Expense")
    suspend fun deleteAllExpenses()

    // Delete an existing expense
    @Query("DELETE FROM Expense WHERE id = :expenseId")
    suspend fun deleteExpense(expenseId: Int)
}