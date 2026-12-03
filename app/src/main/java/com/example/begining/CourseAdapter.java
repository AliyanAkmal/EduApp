package com.example.begining;

import android.content.Context;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.PopupMenu;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.progressindicator.LinearProgressIndicator;

import java.util.List;
import java.util.Locale;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {

    public interface OnCourseActionListener {
        void onCourseClick(Course course);
        void onCourseUpdate(Course course, int newProgress);
        void onCourseDelete(Course course);
    }

    private final Context context;
    private List<Course> courseList;
    private final OnCourseActionListener listener;
    private int selectedPosition = -1;

    public CourseAdapter(Context context, List<Course> courseList, OnCourseActionListener listener) {
        this.context = context;
        this.courseList = courseList;
        this.listener = listener;
    }

    public void updateList(List<Course> newList) {
        this.courseList = newList;
        notifyDataSetChanged();
    }

    public Course getSelectedCourse() {
        if (selectedPosition >= 0 && selectedPosition < courseList.size()) {
            return courseList.get(selectedPosition);
        }
        return null;
    }

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_course, parent, false);
        return new CourseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseViewHolder holder, int position) {
        Course course = courseList.get(position);

        holder.tvCourseCategory.setText(course.getCategory());
        holder.tvCourseTitle.setText(course.getTitle());
        holder.tvCourseInstructor.setText(course.getInstructor());
        holder.pbCourseProgress.setProgress(course.getProgress());
        holder.tvCourseProgress.setText(String.format(Locale.getDefault(), "%d%%", course.getProgress()));

        // Item Click
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCourseClick(course);
            }
        });

        // Long Click for Context Menu selection
        holder.itemView.setOnLongClickListener(v -> {
            selectedPosition = holder.getBindingAdapterPosition();
            return false; // allow context menu creation
        });

        // Popup Menu Trigger
        holder.btnCourseMore.setOnClickListener(v -> showPopupMenu(v, course));
    }

    private void showPopupMenu(View view, Course course) {
        PopupMenu popupMenu = new PopupMenu(context, view);
        popupMenu.getMenuInflater().inflate(R.menu.menu_course_item, popupMenu.getMenu());

        popupMenu.setOnMenuItemClickListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.popup_view_details) {
                if (listener != null) listener.onCourseClick(course);
                return true;
            } else if (itemId == R.id.popup_mark_completed) {
                if (listener != null) listener.onCourseUpdate(course, 100);
                return true;
            } else if (itemId == R.id.popup_delete) {
                if (listener != null) listener.onCourseDelete(course);
                return true;
            }
            return false;
        });

        popupMenu.show();
    }

    @Override
    public int getItemCount() {
        return courseList != null ? courseList.size() : 0;
    }

    public static class CourseViewHolder extends RecyclerView.ViewHolder implements View.OnCreateContextMenuListener {

        TextView tvCourseCategory, tvCourseTitle, tvCourseInstructor, tvCourseProgress;
        LinearProgressIndicator pbCourseProgress;
        ImageView btnCourseMore;

        public CourseViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCourseCategory = itemView.findViewById(R.id.tvCourseCategory);
            tvCourseTitle = itemView.findViewById(R.id.tvCourseTitle);
            tvCourseInstructor = itemView.findViewById(R.id.tvCourseInstructor);
            tvCourseProgress = itemView.findViewById(R.id.tvCourseProgress);
            pbCourseProgress = itemView.findViewById(R.id.pbCourseProgress);
            btnCourseMore = itemView.findViewById(R.id.btnCourseMore);

            // Register Context Menu
            itemView.setOnCreateContextMenuListener(this);
        }

        @Override
        public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
            menu.setHeaderTitle("Select Action");
            menu.add(0, R.id.ctx_view_details, 0, "View Details");
            menu.add(0, R.id.ctx_edit_progress, 1, "Update Progress (+10%)");
            menu.add(0, R.id.ctx_delete, 2, "Delete Course");
        }
    }
}
