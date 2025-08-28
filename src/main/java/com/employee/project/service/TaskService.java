package com.employee.project.service;

import com.employee.project.entity.Task;

import java.util.List;

public interface TaskService {

    Task createTask(Task task);
    Task getTaskById(Long id);
    List<Task> getAllTasks();
    Task updateTask(Long id,Task task);
    void deleteTask(Long id);

}
