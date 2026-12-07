package com.example.taskmanager;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final List<Task> tasks = new CopyOnWriteArrayList<>();
    private final AtomicLong counter = new AtomicLong();

    @GetMapping
    public List<Task> all() {
        return tasks;
    }

    @PostMapping
    public Task create(@RequestBody Task task) {
        Task saved = new Task(counter.incrementAndGet(), task.title(), task.done());
        tasks.add(saved);
        return saved;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        tasks.removeIf(t -> t.id().equals(id));
    }
}