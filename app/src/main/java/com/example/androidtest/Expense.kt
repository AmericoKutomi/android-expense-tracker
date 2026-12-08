package com.example.androidtest

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity        // Entity indicates that the data class will be a table
data class Expense(     // Expense is the main class in this application
    @PrimaryKey(autoGenerate = true)  // @PrimaryKey indicates that the next field is the primary key
    val id: Int = 0,
    val description: String,
    val amount: Double
)