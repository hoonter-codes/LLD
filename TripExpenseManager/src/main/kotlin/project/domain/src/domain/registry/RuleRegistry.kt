package org.example.project.domain.src.domain.registry

import org.example.project.data.src.data.repo_impl.TripExpenseDataImpl
import org.example.project.domain.src.domain.repositories.ExpenseRule
import org.example.project.domain.src.domain.repositories.TripLevelRule
import org.example.project.domain.src.domain.rules.ExpenseNotAllowedRule
import org.example.project.domain.src.domain.rules.ExpenseTogethernessRule
import org.example.project.domain.src.domain.rules.MaxExpenseAmountRule
import org.example.project.domain.src.domain.rules.MaxTripAmountRule
import org.example.project.models.src.entities.ExpenseType

class RuleRegistry {

    fun getValidExpenseRules(expenseType: ExpenseType): List<ExpenseRule> {
        val expenseTypeBasedRules = mapOf(
            ExpenseType.ENTERTAINMENT to listOf<ExpenseRule>(ExpenseNotAllowedRule()),
            ExpenseType.RESTAURANT to listOf<ExpenseRule>(MaxExpenseAmountRule(500)),
            ExpenseType.TRAVEL to listOf<ExpenseRule>(MaxExpenseAmountRule(500)),
        )

        return expenseTypeBasedRules[expenseType] ?: listOf<ExpenseRule>(ExpenseNotAllowedRule())
    }

    fun getValidTripRules(): List<TripLevelRule> = listOf(MaxTripAmountRule(700), ExpenseTogethernessRule(TogethernessRuleRegistry))


}