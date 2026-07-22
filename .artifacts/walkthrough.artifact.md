# Результаты реализации — Приложение "Editor"

Приложение "Editor" успешно реализовано. Теперь это полноценный текстовый редактор с локальным хранением данных.

## Что было сделано

### 1. Слой данных (Room)
- Создана сущность [Note.kt](file:///home/marvel/AndroidStudioProjects/editor/app/src/main/java/com/example/editor/data/Note.kt) для хранения заметок.
- Реализован [NoteDao.kt](file:///home/marvel/AndroidStudioProjects/editor/app/src/main/java/com/example/editor/data/NoteDao.kt) с методами получения, вставки и удаления.
- Настроена база данных [NoteDatabase.kt](file:///home/marvel/AndroidStudioProjects/editor/app/src/main/java/com/example/editor/data/NoteDatabase.kt).

### 2. Бизнес-логика (ViewModel)
- [NoteViewModel.kt](file:///home/marvel/AndroidStudioProjects/editor/app/src/main/java/com/example/editor/ui/NoteViewModel.kt) управляет потоком данных между базой и экранами.

### 3. Пользовательский интерфейс (Compose)
- **Список заметок**: [NoteListScreen.kt](file:///home/marvel/AndroidStudioProjects/editor/app/src/main/java/com/example/editor/ui/NoteListScreen.kt) отображает все заметки. Каждую заметку можно удалить нажатием на иконку корзины.
- **Редактор**: [NoteEditScreen.kt](file:///home/marvel/AndroidStudioProjects/editor/app/src/main/java/com/example/editor/ui/NoteEditScreen.kt) позволяет создавать новые заметки и редактировать существующие.

### 4. Навигация
- В [MainActivity.kt](file:///home/marvel/AndroidStudioProjects/editor/app/src/main/java/com/example/editor/MainActivity.kt) настроен `NavHost` для переключения между списком и редактором.

## Как проверить
1. Запустите приложение.
2. Нажмите на кнопку **"+"**, чтобы создать новую заметку.
3. Введите заголовок и текст, затем нажмите на иконку **"Сохранить"** (дискета).
4. Нажмите на созданную заметку в списке, чтобы отредактировать её.
5. Нажмите на иконку **корзины**, чтобы удалить заметку.

> [!TIP]
> Все заметки сохраняются в локальной базе данных `note_database`. Они не пропадут после перезагрузки приложения.
