package com.example.editor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.editor.data.NoteDatabase
import com.example.editor.data.NoteRepository
import com.example.editor.ui.NoteEditScreen
import com.example.editor.ui.NoteListScreen
import com.example.editor.ui.NoteViewModel
import com.example.editor.ui.NoteViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val database = NoteDatabase.getDatabase(this)
        val repository = NoteRepository(database.noteDao)
        val factory = NoteViewModelFactory(repository)
        val viewModel = ViewModelProvider(this, factory)[NoteViewModel::class.java]

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    
                    NavHost(navController = navController, startDestination = "note_list") {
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
