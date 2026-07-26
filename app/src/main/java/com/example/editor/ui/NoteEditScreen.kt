package com.example.editor.ui

// Розмітка Compose (Column, Row, Spacer, Padding)
import androidx.compose.foundation.layout.*

// Набір стандартних іконок
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Save

// Компоненти Material Design 3 (Text, TextField, Button, TopAppBar)
import androidx.compose.material3.*

// Compose Runtime для управління станом усередині екрана
import androidx.compose.runtime.*

// Модифікатори та одиниці виміру
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Сутність Нотатка
import com.example.editor.data.Note

/**
 * Екран для створення нової або редагування старої нотатки.
 *
 * @param viewModel ViewModel для збереження даних.
 * @param noteId ID нотатки (-1, якщо це нова нотатка).
 * @param onBack Функція для повернення назад.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteEditScreen(
    viewModel: NoteViewModel,
    noteId: Int?,
    onBack: () -> Unit
) {
    // Тимчасовий стан полів вводу
    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }
    var existingNote by remember { mutableStateOf<Note?>(null) }

    // Виконується один раз при вході на екран — завантажуємо дані, якщо ми редагуємо
    LaunchedEffect(noteId) {
        if (noteId != null && noteId != -1) {
            existingNote = viewModel.getNoteById(noteId)
            existingNote?.let {
                title = it.title
                content = it.content
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (noteId == null || noteId == -1) "New Note" else "Edit Note") },
                navigationIcon = {
                    // Кнопка "Назад"
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    // Кнопка "Зберегти"
                    IconButton(onClick = {
                        val note = Note(
                            id = existingNote?.id ?: 0,
                            title = title,
                            content = content
                        )
                        viewModel.insert(note)
                        onBack() // Після збереження повертаємось до списку
                    }) {
                        Icon(Icons.Default.Save, contentDescription = "Save")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            // Поле для заголовка
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Title") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            // Поле для тексту нотатки
            OutlinedTextField(
                value = content,
                onValueChange = { content = it },
                label = { Text("Content") },
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f), // Займає весь доступний простір по вертикалі
                singleLine = false
            )
        }
    }
}
