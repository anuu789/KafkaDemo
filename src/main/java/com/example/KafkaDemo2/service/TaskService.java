package com.example.KafkaDemo2.service;

import com.example.KafkaDemo2.entity.Task;
import com.example.KafkaDemo2.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private KafkaTemplate<String, Task> kafkaTemplate;


    public Task createTask(Task task) {
        Task savedTask = taskRepository.save(task);
        kafkaTemplate.send("task-topic", savedTask);
        return savedTask;
    }


    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }
}