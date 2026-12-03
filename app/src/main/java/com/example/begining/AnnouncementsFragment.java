package com.example.begining;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class AnnouncementsFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_announcements, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewAnnouncements);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        List<Announcement> list = new ArrayList<>();
        list.add(new Announcement("Assignment 3 Released", "Today", "Assignment 3 on Adapters, Data Sources, Menus, and Navigation components is now live."));
        list.add(new Announcement("Midterm Exam Schedule", "Yesterday", "Midterm exams will commence next week. Please check your course portal."));
        list.add(new Announcement("Guest Lecture: Android Architecture", "3 days ago", "Join us this Friday for an interactive session on modern Android app architecture."));

        AnnouncementAdapter adapter = new AnnouncementAdapter(getContext(), list);
        recyclerView.setAdapter(adapter);

        return view;
    }
}
