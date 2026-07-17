package com.sreeja.taskmanagementboard.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sreeja.taskmanagementboard.entity.Task;
import com.sreeja.taskmanagementboard.entity.User;
import com.sreeja.taskmanagementboard.repository.TaskRepository;
import com.sreeja.taskmanagementboard.repository.UserRepository;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository;


    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }


    public List<Task> getTasksByUser(Long userId) {

        return taskRepository
                .findByUserIdOrderByDueDateAscCreatedAtAsc(userId);
    }


    public Task saveTask(Task task) {

        if (task.getUser() != null) {

            User user = userRepository
                    .findById(task.getUser().getId())
                    .orElse(null);

            task.setUser(user);
        }

        return taskRepository.save(task);
    }


    public Task updateTask(Long id, Task taskDetails) {

        Task task = taskRepository.findById(id).orElse(null);

        if (task != null) {

            task.setTitle(taskDetails.getTitle());
            task.setDescription(taskDetails.getDescription());
            task.setStatus(taskDetails.getStatus());
            task.setPriority(taskDetails.getPriority());
            task.setDueDate(taskDetails.getDueDate());

            return taskRepository.save(task);
        }

        return null;
    }


    public void deleteTask(Long id) {

        taskRepository.deleteById(id);
    }


    public Task updateStatus(Long id, String status) {

        Task task = taskRepository.findById(id).orElse(null);

        if (task != null) {

            task.setStatus(status);

            return taskRepository.save(task);
        }

        return null;
    }

}