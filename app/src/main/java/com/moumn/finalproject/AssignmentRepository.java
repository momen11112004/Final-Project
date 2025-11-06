package com.moumn.finalproject;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class AssignmentRepository {
    private AssignmentDao dao;
    private Executor executor = Executors.newSingleThreadExecutor();

    public AssignmentRepository(Application application) {
        AppDatabase db = AppDatabase.getInstance(application);
        dao = db.assignmentDao();
    }

    public LiveData<List<Assignment>> getAllAssignments() {
        return dao.getAllAssignments();
    }

    public LiveData<List<Assignment>> getAssignmentsByStatus(String status) {
        return dao.getAssignmentsByStatus(status);
    }

    public LiveData<Integer> getCountAll() {
        return dao.getCountAll();
    }

    public LiveData<Integer> getCountByStatus(String status) {
        return dao.getCountByStatus(status);
    }

    public void insert(final Assignment assignment) {
        executor.execute(() -> dao.insertAssignment(assignment));
    }

    public void update(final Assignment assignment) {
        executor.execute(() -> dao.updateAssignment(assignment));
    }

    public void delete(final Assignment assignment) {
        executor.execute(() -> dao.deleteAssignment(assignment));
    }

    public void deleteAllAssignments() {
        executor.execute(() -> dao.deleteAllAssignments());
    }

}