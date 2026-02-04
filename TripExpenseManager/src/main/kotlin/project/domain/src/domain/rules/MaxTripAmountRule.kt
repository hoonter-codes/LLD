package org.example.project.domain.src.domain.rules

import org.example.project.domain.src.domain.repositories.TripExpenseData
import org.example.project.domain.src.domain.repositories.TripLevelRule
import org.example.project.models.src.entities.TripExpense
import org.example.project.models.src.exceptions.Violation

class MaxTripAmountRule(
    private val maxAmount: Int,
) : TripLevelRule {

    override fun validateExpense(
        expense: TripExpense,
        previousExpenses: List<TripExpense>
    ): Violation? {
        var tripExpenseTillNow = expense.expenseAmount
        previousExpenses.forEach { expenseFromSameTrip ->
            tripExpenseTillNow += expenseFromSameTrip.expenseAmount
        }

        return if (maxAmount <= tripExpenseTillNow) {
            Violation("Adding the expense with expenseId: ${expense.expenseId} exceeds the maximum allowed amount spent on a trip")
        } else null
    }
}