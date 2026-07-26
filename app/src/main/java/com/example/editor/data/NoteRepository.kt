package com.example.editor.data

// Потоки даних Flow
import kotlinx.coroutines.flow.Flow

/**
 * Репозиторій для нотаток.
 * Слугує "чистим" посередником між базою даних (DAO) та бізнес-логікою (ViewModel).
 */
class NoteRepository(private val noteDao: NoteDao) {
    
    /**
     * Потік усіх нотаток для відображення в списку.
     */
    val allNotes: Flow<List<Note>> = noteDao.getAllNotes()

    /**
     * Пошук нотатки за ID.
     */
    suspend fun getNoteById(id: Int): Note? = noteDao.getNoteById(id)

    /**
     * Збереження нової або оновленої нотатки.
     */
    suspend fun insert(note: Note) = noteDao.insertNote(note)

    /**
     * Видалення нотатки.
     */
    suspend fun delete(note: Note) = noteDao.deleteNote(note)
}
