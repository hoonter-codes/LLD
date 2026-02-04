package org.example.project.domain.src.domain.rules

import org.example.project.domain.src.domain.repositories.ExpenseRule
import org.example.project.models.src.entities.TripExpense
import org.example.project.models.src.exceptions.Violation

class MaxExpenseAmountRule(
    private val maxAllowedAmount: Int,
) : ExpenseRule {

    override fun validateExpense(expense: TripExpense): Violation? {
        return if (maxAllowedAmount <= expense.expenseAmount) {
            Violation("Trip expense of type: ${expense.expenseType} must be lesser than the maximum allowed amount of $maxAllowedAmount")
        } else null
    }
}