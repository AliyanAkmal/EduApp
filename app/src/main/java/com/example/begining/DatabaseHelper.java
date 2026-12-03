package com.example.begining;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "eduhub.db";
    private static final int DATABASE_VERSION = 1;
    public static final String TABLE_COURSES = "courses";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_TITLE = "title";
    public static final String COLUMN_INSTRUCTOR = "instructor";
    public static final String COLUMN_CATEGORY = "category";
    public static final String COLUMN_PROGRESS = "progress";
    public static final String COLUMN_DESCRIPTION = "description";
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_COURSES_TABLE = "CREATE TABLE " + TABLE_COURSES + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_TITLE + " TEXT,"
                + COLUMN_INSTRUCTOR + " TEXT,"
                + COLUMN_CATEGORY + " TEXT,"
                + COLUMN_PROGRESS + " INTEGER,"
                + COLUMN_DESCRIPTION + " TEXT" + ")";
        db.execSQL(CREATE_COURSES_TABLE);

        // Seed Initial Sample Data
        seedData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COURSES);
        onCreate(db);
    }

    private void seedData(SQLiteDatabase db) {
        insertSampleCourse(db, "Android Application Development", "Prof. Smith",
        "Mobile", 85, "Learn Java, XML, SQLite, Adapters & Navigation");
        insertSampleCourse(db, "Java Software Architecture", "Dr. Johnson",
        "Programming", 60, "Design patterns, Object-Oriented principles, and clean code");
        insertSampleCourse(db, "Database Systems & SQL", "Prof. Davis",
        "Data", 40, "Relational databases, SQL queries, indexing and transactions");
        insertSampleCourse(db, "Web Development with React", "Dr. Wilson",
        "Web", 90, "Frontend web app design, components, and state management");
        insertSampleCourse(db, "Data Structures & Algorithms", "Prof. Brown",
        "Computer Science", 75, "Arrays, Trees, Graphs, Sorting algorithms, and Big-O");
    }

    private void insertSampleCourse(SQLiteDatabase db, String title, String instructor, String category, int progress, String desc) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, title);
        values.put(COLUMN_INSTRUCTOR, instructor);
        values.put(COLUMN_CATEGORY, category);
        values.put(COLUMN_PROGRESS, progress);
        values.put(COLUMN_DESCRIPTION, desc);
        db.insert(TABLE_COURSES, null, values);
    }

    public List<Course> getAllCourses() {
        List<Course> courseList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_COURSES, null, null, null, null, null, COLUMN_ID + " DESC");

        if (cursor != null && cursor.moveToFirst()) {
            do {
                Course course = new Course(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_INSTRUCTOR)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_PROGRESS)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION))
                );
                courseList.add(course);
            } while (cursor.moveToNext());
            cursor.close();
        }
        return courseList;
    }

    public List<Course> getInProgressCourses() {
        List<Course> courseList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String selection = COLUMN_PROGRESS + " < ?";
        String[] selectionArgs = new String[]{"100"};
        Cursor cursor = db.query(TABLE_COURSES, null, selection, selectionArgs, null, null, COLUMN_ID + " DESC");

        if (cursor != null && cursor.moveToFirst()) {
            do {
                Course course = new Course(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_INSTRUCTOR)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_PROGRESS)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION))
                );
                courseList.add(course);
            } while (cursor.moveToNext());
            cursor.close();
        }
        return courseList;
    }

    public long addCourse(Course course) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, course.getTitle());
        values.put(COLUMN_INSTRUCTOR, course.getInstructor());
        values.put(COLUMN_CATEGORY, course.getCategory());
        values.put(COLUMN_PROGRESS, course.getProgress());
        values.put(COLUMN_DESCRIPTION, course.getDescription());
        return db.insert(TABLE_COURSES, null, values);
    }

    public int updateCourseProgress(int id, int progress) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_PROGRESS, progress);
        return db.update(TABLE_COURSES, values, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
    }

    public int deleteCourse(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_COURSES, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
    }
}
