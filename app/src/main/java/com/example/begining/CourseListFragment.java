package com.example.begining;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class CourseListFragment extends Fragment implements CourseAdapter.OnCourseActionListener {

    private static final String ARG_FILTER = "filter_mode";

    public static final String FILTER_ALL = "ALL";
    public static final String FILTER_IN_PROGRESS = "IN_PROGRESS";

    private String filterMode = FILTER_ALL;
    private DatabaseHelper dbHelper;
    private CourseAdapter adapter;
    private RecyclerView recyclerView;
    private TextView tvEmptyCourses;

    public static CourseListFragment newInstance(String filterMode) {
        CourseListFragment fragment = new CourseListFragment();
        Bundle args = new Bundle();
        args.putString(ARG_FILTER, filterMode);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            filterMode = getArguments().getString(ARG_FILTER, FILTER_ALL);
        }
        if (getContext() != null) {
            dbHelper = new DatabaseHelper(getContext());
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_course_list, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewCourses);
        tvEmptyCourses = view.findViewById(R.id.tvEmptyCourses);
        FloatingActionButton fabAddCourse = view.findViewById(R.id.fabAddCourse);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        registerForContextMenu(recyclerView);

        fabAddCourse.setOnClickListener(v -> showAddCourseDialog());

        loadCourses();

        return view;
    }

    public void loadCourses() {
        if (dbHelper == null) return;
        List<Course> courses;
        if (FILTER_IN_PROGRESS.equals(filterMode)) {
            courses = dbHelper.getInProgressCourses();
        } else {
            courses = dbHelper.getAllCourses();
        }

        if (courses.isEmpty()) {
            tvEmptyCourses.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            tvEmptyCourses.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
        }

        if (adapter == null) {
            adapter = new CourseAdapter(getContext(), courses, this);
            recyclerView.setAdapter(adapter);
        } else {
            adapter.updateList(courses);
        }
    }

    public void showAddCourseDialog() {
        if (getContext() == null) return;

        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("Add New Course");

        View dialogView = LayoutInflater.from(getContext()).inflate(R.layout.dialog_add_course, null);
        EditText etTitle = dialogView.findViewById(R.id.etDialogTitle);
        EditText etInstructor = dialogView.findViewById(R.id.etDialogInstructor);
        EditText etCategory = dialogView.findViewById(R.id.etDialogCategory);
        EditText etProgress = dialogView.findViewById(R.id.etDialogProgress);

        builder.setView(dialogView);
        builder.setPositiveButton("Add", (dialog, which) -> {
            String title = etTitle.getText().toString().trim();
            String instructor = etInstructor.getText().toString().trim();
            String category = etCategory.getText().toString().trim();
            String progressStr = etProgress.getText().toString().trim();

            if (title.isEmpty() || instructor.isEmpty()) {
                Toast.makeText(getContext(), "Please fill in course title & instructor", Toast.LENGTH_SHORT).show();
                return;
            }

            int progress = progressStr.isEmpty() ? 0 : Integer.parseInt(progressStr);
            if (progress > 100) progress = 100;

            Course newCourse = new Course(title, instructor,
            category.isEmpty() ? "General" : category, progress, "Custom Course");
            dbHelper.addCourse(newCourse);
            Toast.makeText(getContext(), "Course added successfully!", Toast.LENGTH_SHORT).show();
            loadCourses();
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());
        builder.show();
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        if (adapter == null) return super.onContextItemSelected(item);
        Course selectedCourse = adapter.getSelectedCourse();
        if (selectedCourse == null) return super.onContextItemSelected(item);

        int itemId = item.getItemId();
        if (itemId == R.id.ctx_view_details) {
            onCourseClick(selectedCourse);
            return true;
        } else if (itemId == R.id.ctx_edit_progress) {
            int newProgress = Math.min(100, selectedCourse.getProgress() + 10);
            onCourseUpdate(selectedCourse, newProgress);
            return true;
        } else if (itemId == R.id.ctx_delete) {
            onCourseDelete(selectedCourse);
            return true;
        }

        return super.onContextItemSelected(item);
    }

    @Override
    public void onCourseClick(Course course) {
        if (getContext() == null) return;
        new AlertDialog.Builder(getContext())
                .setTitle(course.getTitle())
                .setMessage("Instructor: " + course.getInstructor() + "\n"
                        + "Category: " + course.getCategory() + "\n"
                        + "Progress: " + course.getProgress() + "%\n\n"
                        + "Description:\n" + course.getDescription())
                .setPositiveButton("Close", (dialog, which) -> dialog.dismiss())
                .show();
    }

    @Override
    public void onCourseUpdate(Course course, int newProgress) {
        dbHelper.updateCourseProgress(course.getId(), newProgress);
        Toast.makeText(getContext(), "Progress updated!", Toast.LENGTH_SHORT).show();
        loadCourses();
    }

    @Override
    public void onCourseDelete(Course course) {
        dbHelper.deleteCourse(course.getId());
        Toast.makeText(getContext(), "Course deleted!", Toast.LENGTH_SHORT).show();
        loadCourses();
    }
}
