package com.example.nhom_1.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "scan_records")
data class ScanRecord(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val ocrText: String,
    val aiAnalysisText: String,
    val timestamp: Long = System.currentTimeMillis()
)
