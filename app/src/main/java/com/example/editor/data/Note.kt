package com.example.editor.data

// Анотації Room для опису таблиці бази даних
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Сутність "Нотатка" (Note).
 * Визначає структуру даних, які зберігаються в базі Room.
 */
@Entity(tableName = "notes")
data class Note(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,               // Унікальний номер (генерується автоматично)
    val title: String,            // Заголовок нотатки
    val content: String,          // Основний текст нотатки
    val timestamp: Long = System.currentTimeMillis() // Час створення/зміни
)
