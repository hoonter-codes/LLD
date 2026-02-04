package org.example.project.domain.src.domain.rules

import org.example.project.domain.src.domain.repositories.ExpenseRule
import org.example.project.models.src.entities.TripExpense
import org.example.project.models.src.exceptions.Violation

class ExpenseNotAllowedRule : ExpenseRule {
    override fun validateExpense(expense: TripExpense): Violation? {
        return Violation("Trip expense of type: ${expense.expenseType} is not allowed")
    }
}