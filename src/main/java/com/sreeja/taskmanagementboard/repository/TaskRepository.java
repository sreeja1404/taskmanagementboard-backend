package com.sreeja.taskmanagementboard.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sreeja.taskmanagementboard.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByUserId(Long userId);

    List<Task> findByUserIdOrderByDueDateAscCreatedAtAsc(Long userId);

}