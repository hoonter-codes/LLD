package org.example.project.domain.src.domain.registry

import org.example.project.models.src.entities.ExpenseType

object TogethernessRuleRegistry {

    fun invoke(): List<ExpenseType> = listOf(ExpenseType.ENTERTAINMENT, ExpenseType.RESTAURANT)
}