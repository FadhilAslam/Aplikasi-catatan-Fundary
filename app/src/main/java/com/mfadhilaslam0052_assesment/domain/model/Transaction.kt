package com.mfadhilaslam0052_assesment.domain.model

data class Transaction(
    val id: Long,
    val title: String,
    val amount: Long,
    val type: TransactionType,
    val category: TransactionCategory,
    val note: String,
    val transactionDate: Long,
    val createdAt: Long,
    val updatedAt: Long,
)

enum class TransactionType {
    INCOME,
    EXPENSE,
}

enum class TransactionCategory {
    SALARY,
    FREELANCE,
    INVESTMENT,
    FOOD,
    TRANSPORT,
    SHOPPING,
    BILLS,
    EDUCATION,
    HEALTH,
    ENTERTAINMENT,
    OTHER,
}

data class TransactionDraft(
    val id: Long? = null,
    val title: String,
    val amount: Long,
    val type: TransactionType,
    val category: TransactionCategory,
    val note: String,
    val transactionDate: Long,
)

enum class SortOrder {
    NEWEST,
    OLDEST,
    AMOUNT_HIGH,
    AMOUNT_LOW,
    NAME,
}

enum class ViewMode {
    LIST,
    GRID,
}
