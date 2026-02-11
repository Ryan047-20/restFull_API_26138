package com.example.question5_task_api.Controller;

import com.example.question5_task_api.model.Task;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final List<Task> tasks = new ArrayList<>();

    // Sample data
    public TaskController() {
        tasks.add(new Task(1L, "watch tutorial", "watch springboot ", false, "LOW", "2026-02-12"));
        tasks.add(new Task(2L, "Do assignment", "Finish Question 5 controller", false, "HIGH", "2026-02-13"));
        tasks.add(new Task(3L, "Practice Postman", "Test all endpoints", true, "MEDIUM", "2026-02-11"));
        tasks.add(new Task(4L, "Upload to GitHub", "Push branch with screenshots", false, "HIGH", "2026-02-14"));
    }

    // Helper: find task by ID
    private Task findById(Long taskId) {
        for (Task t : tasks) {
            if (t.getTaskId().equals(taskId)) {
                return t;
            }
        }
        return null;
    }

    // 1) GET /api/tasks - Get all tasks
    @GetMapping
    public List<Task> getAllTasks() {
        return tasks;
    }

    // 2) GET /api/tasks/{taskId} - Get task by ID
    @GetMapping("/{taskId}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long taskId) {
        Task t = findById(taskId);
        if (t == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(t);
    }

    // 3) GET /api/tasks/status?completed=true/false
    @GetMapping("/status")
    public List<Task> getByStatus(@RequestParam boolean completed) {
        List<Task> result = new ArrayList<>();
        for (Task t : tasks) {
            if (t.isCompleted() == completed) {
                result.add(t);
            }
        }
        return result;
    }

    // 4) GET /api/tasks/priority/{priority}
    @GetMapping("/priority/{priority}")
    public List<Task> getByPriority(@PathVariable String priority) {
        List<Task> result = new ArrayList<>();
        for (Task t : tasks) {
            if (t.getPriority().equalsIgnoreCase(priority)) {
                result.add(t);
            }
        }
        return result;
    }

    // 5) POST /api/tasks - Create new task
    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        tasks.add(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(task);
    }

    // 6) PUT /api/tasks/{taskId} - Update task
    @PutMapping("/{taskId}")
    public ResponseEntity<Task> updateTask(@PathVariable Long taskId, @RequestBody Task updated) {
        Task existing = findById(taskId);
        if (existing == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        existing.setTitle(updated.getTitle());
        existing.setDescription(updated.getDescription());
        existing.setCompleted(updated.isCompleted());
        existing.setPriority(updated.getPriority());
        existing.setDueDate(updated.getDueDate());

        return ResponseEntity.ok(existing);
    }

    // 7) PATCH /api/tasks/{taskId}/complete - Mark completed
    @PatchMapping("/{taskId}/complete")
    public ResponseEntity<Task> markCompleted(@PathVariable Long taskId) {
        Task existing = findById(taskId);
        if (existing == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        existing.setCompleted(true);
        return ResponseEntity.ok(existing);
    }

    // 8) DELETE /api/tasks/{taskId} - Delete task
    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long taskId) {
        Task existing = findById(taskId);
        if (existing == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        tasks.remove(existing);
        return ResponseEntity.noContent().build();
    }
}

