package com.moumn.finalproject;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import java.util.ArrayList;
import java.util.List;

public class AssignmentAdapter extends RecyclerView.Adapter<AssignmentAdapter.AssignmentViewHolder> {

    private List<Assignment> assignments = new ArrayList<>();
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Assignment assignment);
    }

    public Assignment getItemAt(int position) {
        if (assignments == null || position < 0 || position >= assignments.size()) return null;
        return assignments.get(position);
    }

    public void setOnItemClickListener(OnItemClickListener l) {
        this.listener = l;
    }

    public void setAssignments(List<Assignment> list) {
        this.assignments = list;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public AssignmentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_assignment, parent, false);
        return new AssignmentViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull AssignmentViewHolder holder, int position) {
        Assignment a = assignments.get(position);
        holder.tvSubject.setText(a.getSubject());
        holder.tvTitle.setText(a.getTitle());
        holder.tvDue.setText(a.getDueDate());
        holder.tvStatus.setText(a.getStatus());
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onItemClick(a);
        });
    }

    @Override
    public int getItemCount() {
        return assignments != null ? assignments.size() : 0;
    }

    static class AssignmentViewHolder extends RecyclerView.ViewHolder {
        TextView tvSubject, tvTitle, tvDue, tvStatus;

        public AssignmentViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSubject = itemView.findViewById(R.id.tv_subject);
            tvTitle = itemView.findViewById(R.id.tv_title);
            tvDue = itemView.findViewById(R.id.tv_due_date);
            tvStatus = itemView.findViewById(R.id.tv_status);
        }
    }
}
