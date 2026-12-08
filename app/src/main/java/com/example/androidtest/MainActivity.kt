package com.example.androidtest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.androidtest.ui.theme.AndroidTestTheme

// MainActivity class inherits ComponentActivity class
//   and represents the main activity of the application
class MainActivity : ComponentActivity() {
    // onCreate is the method called by Android on the
    //   activity creation and it is where the app initialization
    //   is done.
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()  // this function allows the app to use
        // every space on the screen including all boards.

        // This is where the database is built.
        val database = androidx.room.Room.databaseBuilder(
            applicationContext,   // the context of application
            ExpenseDatabase::class.java,  // which class defines the database
            "expense_database"  // defines the database name
        ).build()

        // The repository is created.
        //   The DAO supplied by the database is injected to the Repository.
        //   Thus, the app is able to access data by this tier.
        val repository = ExpenseRepository(database.expenseDao())

        setContent {
            AndroidTestTheme {
                // repository is passed to the application
                //   so data can be accessed indirectly by
                //   the screens.
                ExpenseNavigation(repository)
            }
        }
    }
}
