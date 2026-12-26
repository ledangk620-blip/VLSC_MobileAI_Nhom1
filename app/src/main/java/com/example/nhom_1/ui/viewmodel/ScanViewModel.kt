package com.example.nhom_1.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.nhom_1.BuildConfig
import com.example.nhom_1.data.local.AppDatabase
import com.example.nhom_1.data.local.ScanRecord
import com.example.nhom_1.data.repository.ScanRepository
import com.google.ai.client.generativeai.GenerativeModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ScanViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ScanRepository

    val allRecords: LiveData<List<ScanRecord>>

    private val _aiResultText = MutableLiveData<String>()
    val aiResultText: LiveData<String> = _aiResultText

    private val _isLoading = MutableLiveData<Boolean>(false)
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    init {
        val database = AppDatabase.getDatabase(application)
        repository = ScanRepository(database.scanRecordDao())
        allRecords = repository.allRecords.asLiveData()
    }

    /**
     * Gửi chuỗi văn bản OCR lên Gemini API để tóm tắt và phân tích.
     * Chặn nếu chuỗi rỗng.
     */
    fun analyzeWithGemini(ocrText: String) {
        val trimmedText = ocrText.trim()

        if (trimmedText.isEmpty()) {
            _errorMessage.value = "⚠️ Văn bản OCR rỗng! Vui lòng chụp/quét hoặc nhập văn bản trước khi gửi AI."
            return
        }

        // Đọc GEMINI_API_KEY từ BuildConfig
        val apiKey = BuildConfig.GEMINI_API_KEY.ifEmpty { "YOUR_GEMINI_API_KEY" }

        if (apiKey == "YOUR_GEMINI_API_KEY" || apiKey.isBlank()) {
            _errorMessage.value = "⚠️ Chưa cấu hình GEMINI_API_KEY trong local.properties!"
        }

        _isLoading.value = true
        _errorMessage.value = null

        viewModelScope.launch {
            try {
                val generativeModel = GenerativeModel(
                    modelName = "gemini-1.5-flash",
                    apiKey = apiKey
                )

                val prompt = "Hãy tóm tắt nội dung chính và giải thích ngắn gọn bằng tiếng Việt cho văn bản sau đây:\n\n$trimmedText"

                val response = withContext(Dispatchers.IO) {
                    generativeModel.generateContent(prompt)
                }

                val aiText = response.text
                if (!aiText.isNullOrEmpty()) {
                    _aiResultText.value = aiText
                    // Lưu kết quả vào Room Database
                    repository.saveScanRecord(ocrText = trimmedText, aiAnalysisText = aiText)
                } else {
                    _aiResultText.value = "Không nhận được phản hồi từ Gemini AI."
                }
            } catch (e: Exception) {
                _errorMessage.value = "Lỗi khi gọi Gemini API: ${e.localizedMessage}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun clearResults() {
        _aiResultText.value = ""
        _errorMessage.value = null
        _isLoading.value = false
    }

    fun clearErrorMessage() {
        _errorMessage.value = null
    }
}
