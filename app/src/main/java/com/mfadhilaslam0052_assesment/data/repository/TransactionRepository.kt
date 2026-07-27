package com.mfadhilaslam0052_assesment.data.repository

import com.mfadhilaslam0052_assesment.domain.model.Transaction
import com.mfadhilaslam0052_assesment.domain.model.TransactionDraft
import kotlinx.coroutines.flow.Flow

interface TransactionRepository {
    fun observeTransactions(): Flow<List<Transaction>>
    fun observeTransaction(id: Long): Flow<Transaction?>
    suspend fun save(draft: TransactionDraft): Long
    suspend fun delete(id: Long): Boolean
    suspend fun deleteAll()
    suspend fun seedSimulationData()
}
