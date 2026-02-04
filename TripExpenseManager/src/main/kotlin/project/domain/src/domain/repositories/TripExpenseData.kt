package org.example.project.domain.src.domain.repositories

import org.example.project.models.src.entities.TripExpense

interface TripExpenseData {

    fun add(expense: TripExpense)

    fun getTripExpenseById(expenseId: Int): TripExpense?

    fun getAllExpensesByTripId(tripId: Int): List<TripExpense>
}