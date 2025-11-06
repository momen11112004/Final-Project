package com.moumn.finalproject;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

public class AddAssignmentFragment extends Fragment {

    private AssignmentViewModel viewModel;

    public AddAssignmentFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_add_assignment, container, false);

        EditText etSubject = view.findViewById(R.id.et_subject);
        EditText etTitle = view.findViewById(R.id.et_title);
        EditText etDue = view.findViewById(R.id.et_due);
        Spinner spinnerStatus = view.findViewById(R.id.spinner_status_add);
        EditText etNotes = view.findViewById(R.id.et_notes_add);
        Button btnSave = view.findViewById(R.id.btn_save_add);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(requireContext(), R.array.status_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStatus.setAdapter(adapter);

        viewModel = new ViewModelProvider(requireActivity()).get(AssignmentViewModel.class);

        btnSave.setOnClickListener(v -> {
            String subject = etSubject.getText().toString().trim();
            String title = etTitle.getText().toString().trim();
            String due = etDue.getText().toString().trim();
            String status = spinnerStatus.getSelectedItem().toString();
            String notes = etNotes.getText().toString().trim();

            if (TextUtils.isEmpty(subject) || TextUtils.isEmpty(title) || TextUtils.isEmpty(due)) {
                Toast.makeText(requireContext(), "Please fill subject, title and due date", Toast.LENGTH_SHORT).show();
                return;
            }

            Assignment a = new Assignment(subject, title, due, status, notes);
            viewModel.insert(a);
            Toast.makeText(requireContext(), "Assignment added", Toast.LENGTH_SHORT).show();
            requireActivity().getSupportFragmentManager().popBackStack();
        });

        return view;
    }
}
