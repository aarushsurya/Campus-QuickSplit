package com.example.campusquicksplit

import androidx.compose.runtime.mutableStateListOf

class QuickSplitManager {

    val expenses = mutableStateListOf<Expense>()

    fun addExpense(expense: Expense) {
        expenses.add(expense)
    }

    fun getTotalSpending(): Double {
        return expenses.sumOf { it.amount }
    }

    fun getBalances(): Map<String, Double> {

        val balances = mutableMapOf<String, Double>()

        for (expense in expenses) {

            val splitAmount =
                expense.amount / expense.participants.size

            for (person in expense.participants) {
                balances[person] =
                    balances.getOrDefault(person, 0.0) - splitAmount
            }

            balances[expense.payer] =
                balances.getOrDefault(expense.payer, 0.0) + expense.amount
        }

        return balances
    }
}
