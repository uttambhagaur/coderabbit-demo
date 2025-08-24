package com.example.coderabbit.service;

import com.example.coderabbit.entity.Task;
import com.example.coderabbit.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    public Task getTaskById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
    }

    public Task createTask(Task task) {
        return repository.save(task);
    }

    public Task updateTask(Long id, Task task) {
        Optional<Task> existing = repository.findById(id);
        if (existing.isEmpty()) {
            throw new RuntimeException("Task not found");
        }
        Task dbTask = existing.get();
        dbTask.setTitle(task.getTitle());
        dbTask.setDescription(task.getDescription());
        dbTask.setCompleted(task.isCompleted());
        return repository.save(dbTask);
    }

    public void deleteTask(Long id) {
        repository.deleteById(id);
    }

    public Task createTask(Task task) {
    Task saved = repository.save(task);
    sendEmailNotification(saved);

    return saved;
}

private void sendEmailNotification(Task task) {
    System.out.println("Sending email: Task created with title " + task.getTitle());
}
}
