package org.example

import org.example.project.data.src.data.repo_impl.TripExpenseDataImpl
import org.example.project.domain.src.domain.registry.RuleRegistry
import org.example.project.domain.src.domain.usecase.RuleEngine
import org.example.project.models.src.entities.ExpenseType
import org.example.project.models.src.entities.TripExpense

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val tripExpenseManager = RuleEngine(
        rulesRegistry = RuleRegistry(),
        repository = TripExpenseDataImpl()
    )
    tripExpenseManager.invoke(
        expenses = listOf(
            TripExpense(
                expenseId = 1,
                tripId = 1,
                expenseType = ExpenseType.ENTERTAINMENT,
                expenseAmount = 500
            ),
            TripExpense(
                expenseId = 2,
                tripId = 1,
                expenseType = ExpenseType.TRAVEL,
                expenseAmount = 400
            ),
            TripExpense(
                expenseId = 3,
                tripId = 1,
                expenseType = ExpenseType.TRAVEL,
                expenseAmount = 200
            ),
            TripExpense(
                expenseId = 4,
                tripId = 1,
                expenseType = ExpenseType.TRAVEL,
                expenseAmount = 150
            ),
            TripExpense(
                expenseId = 5,
                tripId = 1,
                expenseType = ExpenseType.RESTAURANT,
                expenseAmount = 150
            ),

        )
    ).forEach { violation ->
        if (violation != null) {
            println(violation.message)
        }
    }
}