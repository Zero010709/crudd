package com.example.crudapp;

import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    // Простое in-memory хранилище
    private final Map<Long, Task> tasks = new LinkedHashMap<>();
    private final AtomicLong counter = new AtomicLong(1);

    // Внутренний класс вместо отдельной Entity
    public static class Task {
        public Long id;
        public String title;
        public boolean completed;

        public Task() {}
        public Task(Long id, String title, boolean completed) {
            this.id = id;
            this.title = title;
            this.completed = completed;
        }
    }

    // Hello World
    @GetMapping("/hello")
    public String hello() {
        return "Hello World from CRUD API!";
    }

    // READ ALL
    @GetMapping
    public Collection<Task> getAll() {
        return tasks.values();
    }

    // READ ONE
    @GetMapping("/{id}")
    public Task getOne(@PathVariable Long id) {
        return tasks.get(id);
    }

    // CREATE
    @PostMapping
    public Task create(@RequestBody Task task) {
        Long id = counter.getAndIncrement();
        Task newTask = new Task(id, task.title, false);
        tasks.put(id, newTask);
        return newTask;
    }

    // UPDATE
    @PutMapping("/{id}")
    public Task update(@PathVariable Long id, @RequestBody Task task) {
        Task existing = tasks.get(id);
        if (existing == null) return null;
        existing.title = task.title;
        existing.completed = task.completed;
        return existing;
    }

    // DELETE
    @DeleteMapping("/{id}")
    public Task delete(@PathVariable Long id) {
        return tasks.remove(id);
    }
}