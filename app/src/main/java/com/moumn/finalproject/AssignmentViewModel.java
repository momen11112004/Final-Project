package com.moumn.finalproject;


import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;


import java.util.List;

public class AssignmentViewModel extends AndroidViewModel {
    private AssignmentRepository repository;
    private MutableLiveData<String> searchQuery = new MutableLiveData<>("");

    public AssignmentViewModel(@NonNull Application application) {
        super(application);
        repository = new AssignmentRepository(application);
    }

    public LiveData<List<Assignment>> getAllAssignments() {
        return repository.getAllAssignments();
    }

    public LiveData<List<Assignment>> getAssignmentsByStatus(String status) {
        return repository.getAssignmentsByStatus(status);
    }

    public LiveData<Integer> getCountAll() {
        return repository.getCountAll();
    }

    public LiveData<Integer> getCountByStatus(String status) {
        return repository.getCountByStatus(status);
    }

    public void insert(Assignment a) {
        repository.insert(a);
    }

    public void update(Assignment a) {
        repository.update(a);
    }

    public void delete(Assignment a) {
        repository.delete(a);
    }

    public LiveData<String> getSearchQuery() {
        return searchQuery;
    }

    public void setSearchQuery(String q) {
        searchQuery.setValue(q == null ? "" : q);
    }

    public void deleteAllAssignments() {
        repository.deleteAllAssignments();
    }

}
