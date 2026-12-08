package com.example.androidtest

import androidx.room.Database
import androidx.room.RoomDatabase

// @Database identifies this class as a Room database
@Database(
    entities = [Expense::class],  // which classes represent tables in the database
    version = 1  // defines the scheme version number
)
abstract class ExpenseDatabase : RoomDatabase() {
    // ExpenseDatabase inherits from RoomDatabase and
    //   Room implements it automatically
    abstract fun expenseDao(): ExpenseDao
    // expenseDao allows other app part to execute database operations
    //  The sequence is 1) Expense defines the data structure
    //    2) ExpenseDatabase registers this entity in the database
    //    3) ExpenseDao defines hos data are inserted, queried, updated or deleted.
}