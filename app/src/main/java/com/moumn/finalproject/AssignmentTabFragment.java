package com.moumn.finalproject;


import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class AssignmentTabFragment extends Fragment implements AssignmentAdapter.OnItemClickListener {

    private static final String ARG_STATUS = "status";
    private String status;
    private AssignmentViewModel viewModel;
    private AssignmentAdapter adapter;
    private List<Assignment> fullList = new ArrayList<>();

    public static AssignmentTabFragment newInstance(String status) {
        AssignmentTabFragment fragment = new AssignmentTabFragment();
        Bundle args = new Bundle();
        args.putString(ARG_STATUS, status);
        fragment.setArguments(args);
        return fragment;
    }

    public AssignmentTabFragment() {
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) status = getArguments().getString(ARG_STATUS);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_assignment_tab, container, false);
        RecyclerView rv = view.findViewById(R.id.recycler_view_assignments);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new AssignmentAdapter();
        adapter.setOnItemClickListener(this);
        rv.setAdapter(adapter);

        viewModel = new ViewModelProvider(requireActivity()).get(AssignmentViewModel.class);

        viewModel.getAssignmentsByStatus(status).observe(getViewLifecycleOwner(), assignments -> {
            if (assignments == null) {
                fullList.clear();
                adapter.setAssignments(fullList);
                return;
            }
            fullList = new ArrayList<>(assignments);
            applyFilter(viewModel.getSearchQuery().getValue());
        });

        viewModel.getSearchQuery().observe(getViewLifecycleOwner(), q -> {
            applyFilter(q);
        });

        ItemTouchHelper.SimpleCallback simpleCallback = new ItemTouchHelper.SimpleCallback(0,
                ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT) {
            @Override
            public boolean onMove(@NonNull RecyclerView recyclerView,
                                  @NonNull RecyclerView.ViewHolder viewHolder,
                                  @NonNull RecyclerView.ViewHolder target) {
                return false;
            }

            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                int pos = viewHolder.getAdapterPosition();
                Assignment toDelete = adapter.getItemAt(pos);
                viewModel.delete(toDelete);
                Toast.makeText(requireContext(), "Deleted", Toast.LENGTH_SHORT).show();
            }
        };

        new ItemTouchHelper(simpleCallback).attachToRecyclerView(rv);

        return view;
    }

    private void applyFilter(String query) {
        if (query == null) query = "";
        String q = query.trim().toLowerCase(Locale.getDefault());
        if (q.isEmpty()) {
            adapter.setAssignments(fullList);
        } else {
            List<Assignment> filtered = new ArrayList<>();
            for (Assignment a : fullList) {
                if ((a.getSubject() != null && a.getSubject().toLowerCase().contains(q)) ||
                        (a.getTitle() != null && a.getTitle().toLowerCase().contains(q)) ||
                        (a.getNotes() != null && a.getNotes().toLowerCase().contains(q)) ||
                        (a.getDueDate() != null && a.getDueDate().toLowerCase().contains(q))) {
                    filtered.add(a);
                }
            }
            adapter.setAssignments(filtered);
        }
    }

    @Override
    public void onItemClick(Assignment assignment) {
        AssignmentDetailFragment detail = AssignmentDetailFragment.newInstance(assignment.getId());
        requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, detail)
                .addToBackStack(null)
                .commit();
    }
}
