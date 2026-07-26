package com.example.editor

// Базові класи Android для роботи з активностями та станом додатка
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

// Jetpack Compose UI для побудови інтерфейсу
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier

// Класи для управління ViewModel
import androidx.lifecycle.ViewModelProvider

// Компоненти навігації Jetpack Compose
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

// Рівень даних: база даних та репозиторій
import com.example.editor.data.NoteDatabase
import com.example.editor.data.NoteRepository

// Рівень інтерфейсу: ViewModel, фабрика та екрани
import com.example.editor.ui.NoteEditScreen
import com.example.editor.ui.NoteListScreen
import com.example.editor.ui.NoteViewModel
import com.example.editor.ui.NoteViewModelFactory

/**
 * Головна активність додатка "Editor".
 * Тут ініціалізуються основні компоненти (БД, Репозиторій) та налаштовується навігація.
 */
class MainActivity : ComponentActivity() {
    /**
     * Викликається при створенні активності.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Ініціалізація бази даних та репозиторію
        val database = NoteDatabase.getDatabase(this)
        val repository = NoteRepository(database.noteDao)

        // Створення фабрики для ViewModel, щоб передати репозиторій
        val factory = NoteViewModelFactory(repository)
        val viewModel = ViewModelProvider(this, factory)[NoteViewModel::class.java]

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    
                    // Налаштування "дорожньої карти" екранів додатка
                    NavHost(navController = navController, startDestination = "note_list") {
                        // Екран списку нотаток
                        composable("note_list") {
                            NoteListScreen(
                                viewModel = viewModel,
                                onNoteClick = { note ->
                                    navController.navigate("note_edit/${note.id}")
                                },
                                onAddNoteClick = {
                                    navController.navigate("note_edit/-1")
                                }
                            )
                        }
                        // Екран редагування/створення нотатки
                        composable(
                            route = "note_edit/{noteId}",
                            arguments = listOf(navArgument("noteId") { type = NavType.IntType })
                        ) { backStackEntry ->
                            val noteId = backStackEntry.arguments?.getInt("noteId")
                            NoteEditScreen(
                                viewModel = viewModel,
                                noteId = noteId,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
