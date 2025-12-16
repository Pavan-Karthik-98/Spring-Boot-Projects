package com.unt.task.service.impl;

import com.unt.task.dto.TaskDto;
import com.unt.task.entity.Task;
import com.unt.task.exception.ResourceNotFoundException;
import com.unt.task.repository.TaskRepository;
import com.unt.task.service.TaskService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskServiceImpl implements TaskService {


    private TaskRepository taskRepository;
    private ModelMapper modelMapper;

    public TaskServiceImpl(TaskRepository taskRepository,ModelMapper modelMapper) {
        this.taskRepository = taskRepository;
        this.modelMapper = modelMapper;
    }


    @Override
    public TaskDto addTask(TaskDto taskDto) {
        // convert task dto to task entity
        Task task = modelMapper.map(taskDto, Task.class);
        // save task entity into db
        Task savedTask = taskRepository.save(task);
        // convert saved task entity to task dto
        TaskDto savedTaskDto = modelMapper.map(savedTask, TaskDto.class);

        return savedTaskDto;
    }

    @Override
    public TaskDto getTaskById(Long id) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task with id: " + id + " not found"));

        return modelMapper.map(task,TaskDto.class);
    }

    @Override
    public List<TaskDto> getAllTasks() {
        List<Task> tasks = taskRepository.findAll();

        return tasks.stream().map(task -> modelMapper.map(task,TaskDto.class)).collect(Collectors.toList());
    }

    @Override
    public TaskDto updateTask(TaskDto taskDto, Long id) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task with id: " + id + " not found"));

        task.setTitle(taskDto.getTitle());
        task.setDescription(taskDto.getDescription());
        task.setCompleted(taskDto.isCompleted());

        Task updatedTask = taskRepository.save(task);

        return modelMapper.map(updatedTask,TaskDto.class);
    }

    @Override
    public void deleteTaskById(Long id) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task with id: " + id + " not found"));
        taskRepository.deleteById(id);
    }

    @Override
    public TaskDto completeTask(Long id) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task with id: " + id + " not found"));
        task.setCompleted(Boolean.TRUE);
        Task updatedTask = taskRepository.save(task);
        return modelMapper.map(updatedTask,TaskDto.class);
    }

    @Override
    public TaskDto inCompleteTask(Long id) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task with id: " + id + " not found"));
        task.setCompleted(Boolean.FALSE);
        Task updatedTask = taskRepository.save(task);
        return modelMapper.map(updatedTask,TaskDto.class);
    }
}
