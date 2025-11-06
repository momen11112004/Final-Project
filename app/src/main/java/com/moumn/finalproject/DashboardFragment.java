package com.moumn.finalproject;


import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;


public class DashboardFragment extends Fragment {

    private AssignmentViewModel viewModel;
    private TextView tvTotal, tvPending, tvInProgress, tvSubmitted;

    public DashboardFragment() {
    }

    @SuppressLint("SetTextI18n")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);
        tvTotal = view.findViewById(R.id.totalAssignmentsText);
        tvPending = view.findViewById(R.id.pendingAssignmentsText);
        tvInProgress = view.findViewById(R.id.inProgressAssignmentsText);
        tvSubmitted = view.findViewById(R.id.submittedAssignmentsText);

        viewModel = new ViewModelProvider(requireActivity()).get(AssignmentViewModel.class);

        viewModel.getCountAll().observe(getViewLifecycleOwner(), count -> tvTotal.setText("Total Assignments: "+String.valueOf(count == null ? 0 : count)));
        viewModel.getCountByStatus("Pending").observe(getViewLifecycleOwner(), c -> tvPending.setText("Pending: "+String.valueOf(c == null ? 0 : c)));
        viewModel.getCountByStatus("In Progress").observe(getViewLifecycleOwner(), c -> tvInProgress.setText("In Progress: "+String.valueOf(c == null ? 0 : c)));
        viewModel.getCountByStatus("Submitted").observe(getViewLifecycleOwner(), c -> tvSubmitted.setText("Submitted: "+String.valueOf(c == null ? 0 : c)));

        return view;
    }
}
