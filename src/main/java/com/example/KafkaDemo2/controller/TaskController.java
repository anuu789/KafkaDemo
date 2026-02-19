
package com.example.KafkaDemo2.controller;

import com.example.KafkaDemo2.entity.Task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private com.example.KafkaDemo2.service.TaskService taskService;


    @PostMapping
    public Task addTask(@RequestBody Task task) {

        return taskService.createTask(task);
    }


    @GetMapping
    public List<Task> getTasks() {
        return taskService.getAllTasks();
    }
}