package com.example.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.api.AiApiService
import com.example.data.BookSummary
import com.example.data.BookSummaryRepository
import com.example.data.PhotoAnalysis
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class BookSummarizerViewModel(
    private val repository: BookSummaryRepository
) : ViewModel() {

    // Global Preferences & Dynamic Styling Settings
    var appLanguage by mutableStateOf("bn") // "bn" (Bangla), "en" (English), "ur" (Urdu)
    var designPresetStyle by mutableStateOf("3D_GLASS") // "3D_GLASS" (3D Material/Glassmorphism), "CLEAN" (Clean Minimalist), "EXPRESS" (Material Express)
    var activeTab by mutableStateOf("BOOK_SUMMARIZER") // "BOOK_SUMMARIZER", "PHOTO_ANALYTICS", "THEME_PRESETS", "SAVED_ARCHIVE"

    // Custom App Background & Wallpapers option
    var appBackgroundPreset by mutableStateOf("gradient") // "gradient", "aurora_preset", "custom_image"
    var customBackgroundBase64 by mutableStateOf<String?>(null) // Decoded as custom image preset
    var appBackgroundBlurDp by mutableStateOf(16f) // Customizable blur range (0 to 40)

    // Book Summary Input States
    var bookTitle by mutableStateOf("")
    var author by mutableStateOf("")
    var customNotes by mutableStateOf("")

    // API Source Configuration for Book Summaries
    var selectedSourceMode by mutableStateOf("GEMINI_BUILTIN") // "GEMINI_BUILTIN" or "CUSTOM_API"
    var customApiUrl by mutableStateOf("")
    var customApiKey by mutableStateOf("")
    var customApiFormat by mutableStateOf("OPEN_AI") // "OPEN_AI", "GE_REST", "RAW_PROMPT"

    // Photo Analytics Input States
    var selectedPresetName by mutableStateOf("Landscape_Mountains") // Preset name (or custom image)
    var customPhotoPrompt by mutableStateOf("")
    var simulatedPhotoBase64 by mutableStateOf<String?>("preset") // Preset active state indicator

    // UI Progress feedback
    var isGenerating by mutableStateOf(false)
    var generationError by mutableStateOf<String?>(null)

    // Detailed Pop-up Reading State (Book or Photo Analysis detail dialogs)
    var activeSummaryToShow by mutableStateOf<BookSummary?>(null)
    var activePhotoAnalysisToShow by mutableStateOf<PhotoAnalysis?>(null)

    // Saved History streams from Room
    val savedSummaries: StateFlow<List<BookSummary>> = repository.allSummaries
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val savedPhotoAnalyses: StateFlow<List<PhotoAnalysis>> = repository.allAnalyses
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    /**
     * Executes Book Summarization AI call and persists outcome in Room Database
     */
    fun generateBookSummary(onSuccess: () -> Unit = {}) {
        val titleText = bookTitle.trim()
        if (titleText.isEmpty()) {
            generationError = when (appLanguage) {
                "bn" -> "দয়া করে বইয়ের নামটি লিখুন।"
                "ur" -> "برائے مہربانی کتاب کا نام درج کریں۔"
                else -> "Please write the book title."
            }
            return
        }

        isGenerating = true
        generationError = null

        viewModelScope.launch {
            try {
                val outcome = withContext(Dispatchers.IO) {
                    if (selectedSourceMode == "GEMINI_BUILTIN") {
                        AiApiService.generateBookSummaryWithGemini(
                            bookTitle = titleText,
                            author = author.trim(),
                            customNotes = customNotes.trim(),
                            language = appLanguage
                        )
                    } else {
                        AiApiService.generateBookSummaryWithCustomApi(
                            endpointUrl = customApiUrl.trim(),
                            customApiKey = customApiKey.trim(),
                            apiFormat = customApiFormat,
                            bookTitle = titleText,
                            author = author.trim(),
                            customNotes = customNotes.trim(),
                            language = appLanguage
                        )
                    }
                }

                if (outcome.startsWith("Error:")) {
                    generationError = outcome.replace("Error: ", "")
                } else {
                    val entry = BookSummary(
                        title = titleText,
                        author = author.trim().ifEmpty { "Unknown" },
                        summary = outcome,
                        sourceMode = selectedSourceMode,
                        details = customNotes.trim().ifEmpty { null }
                    )

                    val generatedId = withContext(Dispatchers.IO) {
                        repository.insertSummary(entry)
                    }

                    // Bring details reader view instantly
                    activeSummaryToShow = entry.copy(id = generatedId.toInt())

                    // Reset form inputs
                    bookTitle = ""
                    author = ""
                    customNotes = ""
                    onSuccess()
                }
            } catch (e: Exception) {
                generationError = e.localizedMessage ?: "Unexpected failure."
            } finally {
                isGenerating = false
            }
        }
    }

    /**
     * Executes the modern multi-modal Photo Analytics AI and saves it locally
     */
    fun generatePhotoAnalysis(onSuccess: () -> Unit = {}) {
        isGenerating = true
        generationError = null

        viewModelScope.launch {
            try {
                // Execute standard multi-modal api analyze call
                val outcome = withContext(Dispatchers.IO) {
                    AiApiService.analyzePhotoWithGemini(
                        photoPresetName = selectedPresetName,
                        photoBase64 = simulatedPhotoBase64,
                        customPrompt = customPhotoPrompt.trim(),
                        language = appLanguage
                    )
                }

                if (outcome.startsWith("Error:")) {
                    generationError = outcome.replace("Error: ", "")
                } else {
                    val entry = PhotoAnalysis(
                        photoName = selectedPresetName,
                        photoUriOrPreset = selectedPresetName.replace(" ", "_").lowercase(),
                        analysisResult = outcome,
                        language = appLanguage,
                        rating = if (outcome.contains("ভালো") || outcome.contains("عمدہ") || outcome.contains("8") || outcome.contains("9")) "Good" else "Needs Improvement"
                    )

                    val generatedId = withContext(Dispatchers.IO) {
                        repository.insertAnalysis(entry)
                    }

                    // Open photo detail reader directly
                    activePhotoAnalysisToShow = entry.copy(id = generatedId.toInt())

                    // Reset inputs
                    customPhotoPrompt = ""
                    onSuccess()
                }
            } catch (e: Exception) {
                generationError = e.localizedMessage ?: "Unexpected error during photo analysis."
            } finally {
                isGenerating = false
            }
        }
    }

    // Deletion and Utility methods
    fun deleteBookSummary(id: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteSummaryById(id)
            if (activeSummaryToShow?.id == id) {
                withContext(Dispatchers.Main) { activeSummaryToShow = null }
            }
        }
    }

    fun deletePhotoAnalysis(id: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteAnalysisById(id)
            if (activePhotoAnalysisToShow?.id == id) {
                withContext(Dispatchers.Main) { activePhotoAnalysisToShow = null }
            }
        }
    }

    fun clearAllHistory() {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteAllSummaries()
            repository.deleteAllAnalyses()
        }
    }
}

class BookSummarizerViewModelFactory(
    private val repository: BookSummaryRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(BookSummarizerViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return BookSummarizerViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel custom factory setup")
    }
}
