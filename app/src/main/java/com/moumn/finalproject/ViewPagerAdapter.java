package com.moumn.finalproject;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;


public class ViewPagerAdapter extends FragmentStateAdapter {

    public ViewPagerAdapter(@NonNull Fragment fragment) {
        super(fragment);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        String status;
        if (position == 0) status = "Pending";
        else if (position == 1) status = "In Progress";
        else status = "Submitted";
        return AssignmentTabFragment.newInstance(status);
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}
