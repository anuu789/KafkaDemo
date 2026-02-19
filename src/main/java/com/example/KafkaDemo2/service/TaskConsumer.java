package com.example.KafkaDemo2.service;

import com.example.KafkaDemo2.entity.Task;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Service
public class TaskConsumer {

    @KafkaListener(topics = "task-topic", groupId = "my-first-kafka-group")
    public void listen(@Payload Task task) {
        System.out.println("------------------------------------------");
        System.out.println("KAFKA SE POORA OBJECT MILA:");
        System.out.println("ID: " + task.getId());
        System.out.println("Title: " + task.getTitle());
        System.out.println("Is Completed: " + task.isCompleted());
        System.out.println("Full Object: " + task.toString());
        System.out.println("------------------------------------------");
    }
}