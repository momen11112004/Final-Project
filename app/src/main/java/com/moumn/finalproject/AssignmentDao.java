package com.moumn.finalproject;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface AssignmentDao {
    @Insert
    long insertAssignment(Assignment assignment);

    @Update
    void updateAssignment(Assignment assignment);

    @Delete
    void deleteAssignment(Assignment assignment);

    @Query("SELECT * FROM assignments ORDER BY dueDate ASC")
    LiveData<List<Assignment>> getAllAssignments();

    @Query("SELECT * FROM assignments WHERE status = :status ORDER BY dueDate ASC")
    LiveData<List<Assignment>> getAssignmentsByStatus(String status);

    @Query("SELECT COUNT(*) FROM assignments")
    LiveData<Integer> getCountAll();

    @Query("SELECT COUNT(*) FROM assignments WHERE status = :status")
    LiveData<Integer> getCountByStatus(String status);

    @Query("DELETE FROM assignments")
    void deleteAllAssignments();

}