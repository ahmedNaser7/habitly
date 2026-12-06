package com.naserdev.habitly.domain.repository

import com.naserdev.habitly.domain.entity.Transaction

interface TransactionsRepository {
    fun getTransactions(): List<Transaction>
    fun addTransaction(transaction: Transaction)
    fun editTransaction(transaction: Transaction)
    fun deleteTransaction(transaction: Transaction)
}