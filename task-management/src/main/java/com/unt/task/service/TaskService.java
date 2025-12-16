package com.unt.task.service;

import com.unt.task.dto.TaskDto;

import java.util.List;

public interface TaskService {
    TaskDto addTask(TaskDto taskDto);

    TaskDto getTaskById(Long id);

    List<TaskDto> getAllTasks();

    TaskDto updateTask(TaskDto taskDto, Long id);

    void deleteTaskById(Long id);

    TaskDto completeTask(Long id);

    TaskDto inCompleteTask(Long id);
}
