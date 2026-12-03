# EduHub – Android Application

## 1. Newly Implemented Features
- Course listing using RecyclerView and a custom CourseAdapter.
- Add, view, update progress, and delete courses.
- Popup menus and context menus for course actions.
- Filter courses to show all courses or only in-progress courses.
- Course details displayed through a dialog.

## 2. Data Source
The application uses a local **SQLite database** through the `DatabaseHelper` class. Course records include ID, title, instructor, category, progress, and description. The database supports adding, retrieving, updating, and deleting course records. It also includes sample course data.

## 3. Navigation Flow
Users enter the application through the main dashboard and navigate to the course section. Course tabs allow access to different course views. The course list displays records using RecyclerView. Users can select a course to view its details or use popup and context menus to perform course actions. The Add Course button opens a dialog to add new records.
