package com.moumn.finalproject;


import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

public class AssignmentDetailFragment extends Fragment {
    private static final String ARG_ID = "id";
    private int assignmentId;
    private AssignmentViewModel viewModel;
    private Assignment current;

    public static AssignmentDetailFragment newInstance(int id) {
        AssignmentDetailFragment f = new AssignmentDetailFragment();
        Bundle b = new Bundle();
        b.putInt(ARG_ID, id);
        f.setArguments(b);
        return f;
    }

    public AssignmentDetailFragment() {
    }

    @Override
    public void onCreate(Bundle s) {
        super.onCreate(s);
        if (getArguments() != null) assignmentId = getArguments().getInt(ARG_ID);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_assignment_detail, container, false);

        TextView tvSubject = view.findViewById(R.id.detail_subject);
        TextView tvTitle = view.findViewById(R.id.detail_title);
        TextView tvDue = view.findViewById(R.id.detail_due);
        Spinner spinnerStatus = view.findViewById(R.id.spinner_status);
        EditText etNotes = view.findViewById(R.id.et_notes);
        Button btnSave = view.findViewById(R.id.btn_save);
        Button btnDelete = view.findViewById(R.id.btn_delete);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(requireContext(),
                R.array.status_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStatus.setAdapter(adapter);

        viewModel = new ViewModelProvider(requireActivity()).get(AssignmentViewModel.class);

        viewModel.getAllAssignments().observe(getViewLifecycleOwner(), assignments -> {
            if (assignments == null) return;
            for (Assignment a : assignments) {
                if (a.getId() == assignmentId) {
                    current = a;
                    tvSubject.setText(a.getSubject());
                    tvTitle.setText(a.getTitle());
                    tvDue.setText(a.getDueDate());
                    etNotes.setText(a.getNotes());
                    int pos = 0;
                    if ("Pending".equals(a.getStatus())) pos = 0;
                    else if ("In Progress".equals(a.getStatus())) pos = 1;
                    else pos = 2;
                    spinnerStatus.setSelection(pos);
                    break;
                }
            }
        });

        btnSave.setOnClickListener(v -> {
            if (current == null) return;
            String notes = etNotes.getText().toString().trim();
            String newStatus = spinnerStatus.getSelectedItem().toString();
            current.setNotes(notes);
            current.setStatus(newStatus);
            viewModel.update(current);
            Toast.makeText(requireContext(), "Updated", Toast.LENGTH_SHORT).show();
            requireActivity().getSupportFragmentManager().popBackStack();
        });

        btnDelete.setOnClickListener(v -> {
            if (current == null) return;
            viewModel.delete(current);
            Toast.makeText(requireContext(), "Deleted", Toast.LENGTH_SHORT).show();
            requireActivity().getSupportFragmentManager().popBackStack();
        });

        return view;
    }
}
