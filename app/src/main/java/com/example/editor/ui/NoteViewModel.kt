package com.example.editor.ui

// ViewModel та Coroutines для управління життєвим циклом
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

// Рівень даних
import com.example.editor.data.Note
import com.example.editor.data.NoteRepository

// Flow для реактивного зв'язку
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * ViewModel для нотаток.
 * "Прошарок", який тримає дані для екранів та віддає команди репозиторію.
 */
class NoteViewModel(private val repository: NoteRepository) : ViewModel() {

    /**
     * Потік усіх нотаток, перетворений у StateFlow.
     * Завдяки цьому UI автоматично оновлюється при змінах у БД.
     */
    val allNotes: StateFlow<List<Note>> = repository.allNotes
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    /**
     * Команда на вставку або оновлення нотатки.
     */
    fun insert(note: Note) {
        viewModelScope.launch {
            repository.insert(note)
        }
    }

    /**
     * Команда на видалення нотатки.
     */
    fun delete(note: Note) {
        viewModelScope.launch {
            repository.delete(note)
        }
    }
    
    /**
     * Отримання нотатки для редагування.
     */
    suspend fun getNoteById(id: Int): Note? {
        return repository.getNoteById(id)
    }
}
