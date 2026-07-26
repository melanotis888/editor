package com.example.editor.data

// Анотації Room для SQL-запитів
import androidx.room.*

// Потоки даних Flow для автоматичного оновлення UI
import kotlinx.coroutines.flow.Flow

/**
 * Об'єкт доступу до даних (DAO).
 * Тут ми описуємо, ЯК саме ми працюємо з базою: читаємо, видаляємо, оновлюємо.
 */
@Dao
interface NoteDao {
    /**
     * Отримати всі нотатки, відсортовані за часом (спочатку нові).
     */
    @Query("SELECT * FROM notes ORDER BY timestamp DESC")
    fun getAllNotes(): Flow<List<Note>>

    /**
     * Отримати конкретну нотатку за її ID.
     */
    @Query("SELECT * FROM notes WHERE id = :id")
    suspend fun getNoteById(id: Int): Note?

    /**
     * Додати або оновити нотатку.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: Note)

    /**
     * Видалити нотатку.
     */
    @Delete
    suspend fun deleteNote(note: Note)
}
