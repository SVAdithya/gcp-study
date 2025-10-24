package com.code.gcp.task;

import com.code.gcp.user.UserModel;
import com.code.gcp.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository;

    public TaskModel createTask(TaskModel task, String assigneename) {
        UserModel assignee = userRepository.findByUsername(assigneename);
        task.setAssignee(assignee);
        return taskRepository.save(task);
    }

    public List<TaskModel> findAllTasks() {
        return taskRepository.findAll();
    }

    public Optional<TaskModel> findTaskById(Long id) {
        return taskRepository.findById(id);
    }

    public TaskModel updateTask(Long id, TaskModel taskDetails) {
        TaskModel task = taskRepository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
        task.setTitle(taskDetails.getTitle());
        task.setDescription(taskDetails.getDescription());
        task.setStatus(taskDetails.getStatus());
        if (taskDetails.getAssignee() != null) {
            UserModel assignee = userRepository.findByUsername(taskDetails.getAssignee().getUsername());
            task.setAssignee(assignee);
        }
        return taskRepository.save(task);
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}
