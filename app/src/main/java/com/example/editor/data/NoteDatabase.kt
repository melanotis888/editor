package com.example.editor.data

// Контекст Android для ініціалізації БД
import android.content.Context

// Компоненти Room для роботи з базою даних
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * Основний клас бази даних Room для нотаток.
 */
@Database(entities = [Note::class], version = 1, exportSchema = false)
abstract class NoteDatabase : RoomDatabase() {
    
    /**
     * Надає доступ до методів маніпуляції даними (DAO).
     */
    abstract val noteDao: NoteDao

    companion object {
        @Volatile
        private var INSTANCE: NoteDatabase? = null

        /**
         * Повертає екземпляр бази даних (Singleton).
         * Якщо БД ще немає — створює її.
         */
        fun getDatabase(context: Context): NoteDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    NoteDatabase::class.java,
                    "note_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
