package com.example.begining;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class CourseTabAdapter extends FragmentStateAdapter {

    public CourseTabAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return CourseListFragment.newInstance(CourseListFragment.FILTER_ALL);
            case 1:
                return CourseListFragment.newInstance(CourseListFragment.FILTER_IN_PROGRESS);
            case 2:
                return new AnnouncementsFragment();
            default:
                return CourseListFragment.newInstance(CourseListFragment.FILTER_ALL);
        }
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}
