package com.example.androidtest

// ExpenseRepository class is a middle tier between
//   DAO and the application.
//   ExpenseNavigation doesn't know the database operations
//     and uses ExpenseRepository to reach out them.
class ExpenseRepository(
    private val expenseDao: ExpenseDao
    // DAO is received by the constructor enabling Repository to use
    //  the access operations to the database.
    //  This is an example of Dependency Injection, manually done.
) {

    // forward a new expense to be inserted
    suspend fun insertExpense(expense: Expense) {
        // suspend is used so the execution on the database will
        //   not block the interface to proceed.
        expenseDao.insertExpense(expense)
    }

    // forward one expense to be updated
    suspend fun updateExpense(expense: Expense) {
        expenseDao.updateExpense(expense)
    }

    // get all expenses
    suspend fun getAllExpenses(): List<Expense> {
        return expenseDao.getAllExpenses()
    }

    // asks the deletion of all expenses
    suspend fun deleteAllExpenses() {
        expenseDao.deleteAllExpenses()
    }

    // ask the deletion of one expense
    suspend fun deleteExpense(expenseId: Int) {
        expenseDao.deleteExpense(expenseId)
    }
}