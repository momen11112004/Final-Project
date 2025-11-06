package com.moumn.finalproject;

import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Switch;
import android.widget.Toast;


public class SettingsFragment extends Fragment {

    private Switch switchDarkMode, switchNotifications;
    private Button btnClearData;
    private AssignmentViewModel assignmentViewModel;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_settings, container, false);

        switchDarkMode = view.findViewById(R.id.switch_dark_mode);
        switchNotifications = view.findViewById(R.id.switch_notifications);
        btnClearData = view.findViewById(R.id.btnClearData);

        assignmentViewModel = new ViewModelProvider(requireActivity()).get(AssignmentViewModel.class);

        SharedPreferences prefs = requireContext().getSharedPreferences("AppPrefs", 0);

        boolean isDark = prefs.getBoolean("dark_mode", false);
        boolean notifications = prefs.getBoolean("notifications", true);

        switchDarkMode.setChecked(isDark);
        switchNotifications.setChecked(notifications);

        switchDarkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            }
            prefs.edit().putBoolean("dark_mode", isChecked).apply();
        });

        switchNotifications.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("notifications", isChecked).apply();
            Toast.makeText(requireContext(),
                    isChecked ? "Notifications Enabled" : "Notifications Disabled",
                    Toast.LENGTH_SHORT).show();
        });

        btnClearData.setOnClickListener(v -> {
            new AlertDialog.Builder(requireContext())
                    .setTitle("Delete All Assignments")
                    .setMessage("Are you sure you want to delete all assignments?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        assignmentViewModel.deleteAllAssignments();
                        Toast.makeText(requireContext(), "All assignments deleted", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });

        return view;
    }
}
