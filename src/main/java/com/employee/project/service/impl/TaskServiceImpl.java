package com.employee.project.service.impl;

import com.employee.project.entity.Task;
import com.employee.project.repository.TaskRepository;
import com.employee.project.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Override
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    @Override
    public Task getTaskById(Long id) {
        return taskRepository.findById(id).orElseThrow();
    }

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    public Task updateTask(Long id, Task task) {
     Task task1 =getTaskById(id);
     task1.setTaskName(task.getTaskName());
     return taskRepository.save(task1);
    }

    @Override
    public void deleteTask(Long id) {
    taskRepository.deleteById(id);
    }
}
