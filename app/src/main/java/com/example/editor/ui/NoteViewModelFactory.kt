package com.example.editor.ui

// Lifecycle класи для створення ViewModel з параметрами
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

// Репозиторій
import com.example.editor.data.NoteRepository

/**
 * Фабрика ViewModel.
 * Стандартний інструмент Android, щоб "прокинути" репозиторій у конструктор ViewModel.
 */
class NoteViewModelFactory(private val repository: NoteRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NoteViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return NoteViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
