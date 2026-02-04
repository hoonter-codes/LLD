package org.example.project.domain.src.domain.rules

import org.example.project.domain.src.domain.registry.TogethernessRuleRegistry
import org.example.project.domain.src.domain.repositories.ExpenseRule
import org.example.project.domain.src.domain.repositories.TripExpenseData
import org.example.project.domain.src.domain.repositories.TripLevelRule
import org.example.project.models.src.entities.ExpenseType
import org.example.project.models.src.entities.TripExpense
import org.example.project.models.src.exceptions.Violation

class ExpenseTogethernessRule(
    private val ruleRegistry: TogethernessRuleRegistry,
) : TripLevelRule {

    override fun validateExpense(
        expense: TripExpense,
        previousExpenses: List<TripExpense>
    ): Violation? {
        val expensesTypesNotAllowed = ruleRegistry.invoke().toMutableList()
        if (expensesTypesNotAllowed.contains(expense.expenseType)) {
            expensesTypesNotAllowed.remove(expense.expenseType)
            previousExpenses.forEach { expenseFromSameTrip ->
                if (expensesTypesNotAllowed.contains(expenseFromSameTrip.expenseType))
                    return Violation("Expense of the type: " + expense.expenseType + " is not allowed")
            }
        }
        return null
    }
}