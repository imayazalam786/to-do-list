package com.toDoList.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.toDoList.Entity.Task;
import com.toDoList.Repository.TaskRepository;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Task addTask(String title) {
        return taskRepository.save(new Task(title));
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    public void markAsCompleted(Long id) {
        Task task = taskRepository.findById(id).orElseThrow();
        task.setCompleted(true);
        taskRepository.save(task);
    }
}
