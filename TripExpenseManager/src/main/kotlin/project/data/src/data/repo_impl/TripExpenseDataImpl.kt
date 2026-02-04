package org.example.project.data.src.data.repo_impl

import org.example.project.domain.src.domain.repositories.TripExpenseData
import org.example.project.models.src.entities.TripExpense

class TripExpenseDataImpl : TripExpenseData {

    val listOfExpenses: MutableList<TripExpense> = mutableListOf()

    override fun add(expense: TripExpense) {
        listOfExpenses.add(expense)
    }

    override fun getTripExpenseById(expenseId: Int): TripExpense? {
        listOfExpenses.forEach { expense ->
            if (expense.expenseId == expenseId)
                return expense
        }
        return null
    }

    override fun getAllExpensesByTripId(tripId: Int): List<TripExpense> {
        mutableListOf<TripExpense>().let { list ->
            listOfExpenses.forEach { expense ->
                if (expense.tripId == tripId)
                    list.add(expense)
            }
            return list
        }
    }
}