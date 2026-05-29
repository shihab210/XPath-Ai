package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.AppDatabase
import com.example.data.BookSummaryRepository
import com.example.ui.BookSummarizerScreen
import com.example.ui.BookSummarizerViewModel
import com.example.ui.BookSummarizerViewModelFactory
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Initialize Room persistence layer
        val database = AppDatabase.getDatabase(applicationContext)
        val repository = BookSummaryRepository(
            bookSummaryDao = database.bookSummaryDao(),
            photoAnalysisDao = database.photoAnalysisDao()
        )

        enableEdgeToEdge()
        setContent {
            // Check system default theme alignment
            val systemDark = isSystemInDarkTheme()
            var isDarkTheme by remember { mutableStateOf(systemDark) }

            MyApplicationTheme(darkTheme = isDarkTheme) {
                // Instantiate the main controller ViewModel with our manual constructor injection factory
                val viewModel: BookSummarizerViewModel = viewModel(
                    factory = BookSummarizerViewModelFactory(repository)
                )

                BookSummarizerScreen(
                    viewModel = viewModel,
                    isDarkTheme = isDarkTheme,
                    onToggleTheme = { isDarkTheme = !isDarkTheme }
                )
            }
        }
    }
}

