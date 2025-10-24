package com.code.gcp.task;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping
    public TaskModel createTask(@RequestBody TaskModel task, @RequestParam String assigneename) {
        return taskService.createTask(task, assigneename);
    }

    @GetMapping
    public List<TaskModel> getAllTasks() {
        return taskService.findAllTasks();
    }

    @GetMapping("/{id}")
    public Optional<TaskModel> getTaskById(@PathVariable Long id) {
        return taskService.findTaskById(id);
    }

    @PutMapping("/{id}")
    public TaskModel updateTask(@PathVariable Long id, @RequestBody TaskModel taskDetails) {
        return taskService.updateTask(id, taskDetails);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
    }
}
