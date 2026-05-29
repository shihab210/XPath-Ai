package com.example.data

import android.content.Context
import androidx.room.*
import kotlinx.coroutines.flow.Flow

// --- Book Summary Entity ---
@Entity(tableName = "book_summaries")
data class BookSummary(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val author: String,
    val summary: String,
    val timestamp: Long = System.currentTimeMillis(),
    val sourceMode: String, // "GEMINI_BUILTIN" or "CUSTOM_API"
    val details: String? = null // Optional user query notes
)

// --- Photo Analysis Entity (User-Requested Option) ---
@Entity(tableName = "photo_analyses")
data class PhotoAnalysis(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val photoName: String,
    val photoUriOrPreset: String, // Tracks preset name or reference URI
    val analysisResult: String, // AI output detailing style, quality and tips
    val language: String, // Language used (Bengla / English / Urdu)
    val timestamp: Long = System.currentTimeMillis(),
    val rating: String // Is the photo quality 'Good' or 'Needs Improvement'
)

@Dao
interface BookSummaryDao {
    @Query("SELECT * FROM book_summaries ORDER BY timestamp DESC")
    fun getAllSummaries(): Flow<List<BookSummary>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSummary(summary: BookSummary): Long

    @Query("DELETE FROM book_summaries WHERE id = :id")
    suspend fun deleteSummaryById(id: Int)

    @Query("DELETE FROM book_summaries")
    suspend fun deleteAllSummaries()
}

@Dao
interface PhotoAnalysisDao {
    @Query("SELECT * FROM photo_analyses ORDER BY timestamp DESC")
    fun getAllAnalyses(): Flow<List<PhotoAnalysis>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAnalysis(analysis: PhotoAnalysis): Long

    @Query("DELETE FROM photo_analyses WHERE id = :id")
    suspend fun deleteAnalysisById(id: Int)

    @Query("DELETE FROM photo_analyses")
    suspend fun deleteAllAnalyses()
}

@Database(entities = [BookSummary::class, PhotoAnalysis::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun bookSummaryDao(): BookSummaryDao
    abstract fun photoAnalysisDao(): PhotoAnalysisDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "book_summarizer_db"
                ).fallbackToDestructiveMigration(dropAllTables = true).build()
                INSTANCE = instance
                instance
            }
        }
    }
}

class BookSummaryRepository(
    private val bookSummaryDao: BookSummaryDao,
    private val photoAnalysisDao: PhotoAnalysisDao
) {
    val allSummaries: Flow<List<BookSummary>> = bookSummaryDao.getAllSummaries()
    val allAnalyses: Flow<List<PhotoAnalysis>> = photoAnalysisDao.getAllAnalyses()

    // Book Summary tasks
    suspend fun insertSummary(summary: BookSummary): Long {
        return bookSummaryDao.insertSummary(summary)
    }

    suspend fun deleteSummaryById(id: Int) {
        bookSummaryDao.deleteSummaryById(id)
    }

    suspend fun deleteAllSummaries() {
        bookSummaryDao.deleteAllSummaries()
    }

    // Photo Analysis tasks
    suspend fun insertAnalysis(analysis: PhotoAnalysis): Long {
        return photoAnalysisDao.insertAnalysis(analysis)
    }

    suspend fun deleteAnalysisById(id: Int) {
        photoAnalysisDao.deleteAnalysisById(id)
    }

    suspend fun deleteAllAnalyses() {
        photoAnalysisDao.deleteAllAnalyses()
    }
}
