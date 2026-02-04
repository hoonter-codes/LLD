package org.example.project.domain.src.domain.repositories

import org.example.project.models.src.entities.TripExpense
import org.example.project.models.src.exceptions.Violation

interface ExpenseRule {
    fun validateExpense(expense: TripExpense): Violation?
}