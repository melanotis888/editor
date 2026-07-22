# План реализации — Приложение "Editor"

Создание простого текстового редактора с возможностью просмотра списка заметок, их редактирования, создания и удаления.

## Требуется подтверждение пользователя

> [!IMPORTANT]
> Для хранения данных будет использоваться библиотека **Room**. Я также добавлю **Navigation** для переключения между экранами и **ViewModel** для управления состоянием.

## Предлагаемые изменения

### Конфигурация сборки

#### [MODIFY] [libs.versions.toml](file:///home/marvel/AndroidStudioProjects/editor/gradle/libs.versions.toml)
- Добавление зависимостей для Navigation и Room.
- Обновление версий библиотек до стабильных.

#### [MODIFY] [build.gradle.kts (app)](file:///home/marvel/AndroidStudioProjects/editor/app/build.gradle.kts)
- Подключение плагинов Room (KSP) и необходимых библиотек.

---

### Слой данных (Data Layer)

#### [NEW] [Note.kt](file:///home/marvel/AndroidStudioProjects/editor/app/src/main/java/com/example/editor/data/Note.kt)
- Определение сущности `Note` (id, заголовок, содержание, время создания).

#### [NEW] [NoteDao.kt](file:///home/marvel/AndroidStudioProjects/editor/app/src/main/java/com/example/editor/data/NoteDao.kt)
- Описание функций для работы с БД (вставка, удаление, получение всех заметок).

#### [NEW] [NoteDatabase.kt](file:///home/marvel/AndroidStudioProjects/editor/app/src/main/java/com/example/editor/data/NoteDatabase.kt)
- Основной класс базы данных Room.

#### [NEW] [NoteRepository.kt](file:///home/marvel/AndroidStudioProjects/editor/app/src/main/java/com/example/editor/data/NoteRepository.kt)
- Слой абстракции для доступа к данным.

---

### Пользовательский интерфейс (Compose)

#### [NEW] [NoteViewModel.kt](file:///home/marvel/AndroidStudioProjects/editor/app/src/main/java/com/example/editor/ui/NoteViewModel.kt)
- Логика приложения: хранение списка заметок, обработка нажатий на сохранение/удаление.

#### [NEW] [NoteListScreen.kt](file:///home/marvel/AndroidStudioProjects/editor/app/src/main/java/com/example/editor/ui/NoteListScreen.kt)
- Экран со списком всех заметок.
- Кнопка "+" (Floating Action Button) для создания новой заметки.
- Возможность удаления (иконка корзины).

#### [NEW] [NoteEditScreen.kt](file:///home/marvel/AndroidStudioProjects/editor/app/src/main/java/com/example/editor/ui/NoteEditScreen.kt)
- Экран для написания или редактирования заметки.
- Поля для ввода заголовка и основного текста.
- Кнопка "Сохранить".

#### [MODIFY] [MainActivity.kt](file:///home/marvel/AndroidStudioProjects/editor/app/src/main/java/com/example/editor/MainActivity.kt)
- Настройка навигации (маршруты между списком и редактором).
- Инициализация базы данных.

## План проверки

### Ручная проверка
- Запуск на устройстве.
- Создание заметки -> проверка, что она появилась в списке.
- Редактирование существующей заметки -> проверка сохранения изменений.
- Удаление заметки -> проверка, что она исчезла из списка.
