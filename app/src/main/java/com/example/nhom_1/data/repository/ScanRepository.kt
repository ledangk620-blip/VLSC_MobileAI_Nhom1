package com.example.nhom_1.data.repository

import com.example.nhom_1.data.local.ScanRecord
import com.example.nhom_1.data.local.ScanRecordDao
import kotlinx.coroutines.flow.Flow

class ScanRepository(private val scanRecordDao: ScanRecordDao) {

    val allRecords: Flow<List<ScanRecord>> = scanRecordDao.getAllRecords()

    suspend fun saveScanRecord(ocrText: String, aiAnalysisText: String): Long {
        val record = ScanRecord(ocrText = ocrText, aiAnalysisText = aiAnalysisText)
        return scanRecordDao.insertRecord(record)
    }

    suspend fun deleteScanRecord(record: ScanRecord) {
        scanRecordDao.deleteRecord(record)
    }

    suspend fun clearHistory() {
        scanRecordDao.deleteAll()
    }
}
