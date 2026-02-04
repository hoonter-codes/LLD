package org.example.project.models.src.entities

data class TripExpense (
    val expenseId: Int,
    val tripId: Int,
    val expenseType: ExpenseType,
    val expenseAmount: Int,
)
