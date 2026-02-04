package org.example.project.domain.src.domain.usecase

import org.example.project.domain.src.domain.registry.RuleRegistry
import org.example.project.domain.src.domain.repositories.TripExpenseData
import org.example.project.models.src.entities.TripExpense
import org.example.project.models.src.exceptions.Violation

class RuleEngine(
    private val rulesRegistry: RuleRegistry,
    private val repository: TripExpenseData
) {

    fun invoke(expenses: List<TripExpense>): List<Violation?> {
        val listOfViolations = mutableListOf<Violation>()

        expenses.forEach { expense ->
            val listForCurrentExpense = mutableListOf<Violation>()
            rulesRegistry.getValidExpenseRules(expense.expenseType).forEach { rule ->
                rule.validateExpense(expense).let { maybeViolation ->
                    if (maybeViolation != null) {
                        listForCurrentExpense.add(maybeViolation)
                    }
                }
            }

            val previousExpenses = repository.getAllExpensesByTripId(expense.tripId)

            rulesRegistry.getValidTripRules().forEach { rule ->
                rule.validateExpense(expense, previousExpenses).let { maybeViolation ->
                    if (maybeViolation != null) {
                        listForCurrentExpense.add(maybeViolation)
                    }
                }
            }

            if (listForCurrentExpense.isEmpty())
                repository.add(expense)
            else listOfViolations.addAll(listForCurrentExpense)
        }
        return listOfViolations
    }
}