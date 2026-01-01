package com.example.taskreminder.controller;

import com.example.taskreminder.dto.CreateTaskRequest;
import com.example.taskreminder.dto.TaskResponse;
import com.example.taskreminder.entity.Task;
import com.example.taskreminder.enums.TaskStatus;
import com.example.taskreminder.exception.TaskNotFoundException;
import com.example.taskreminder.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

 private final TaskRepository taskRepository;

 // ---------------- CREATE TASK ----------------
 @PostMapping
 public TaskResponse createTask(@RequestBody CreateTaskRequest request) {
  Task task = buildTaskFromRequest(request);
  Task savedTask = taskRepository.save(task);
  return toResponse(savedTask);
 }

 // ---------------- GET ALL TASKS ----------------
 @GetMapping
 public List<TaskResponse> getAllTasks() {
  return taskRepository.findAll()
          .stream()
          .map(this::toResponse)
          .toList();
 }

 // ---------------- SNOOZE TASK ----------------
 @PatchMapping("/{id}/snooze")
 public TaskResponse snoozeTask(@PathVariable Long id,
                                @RequestParam int minutes) {

  Task task = findTaskById(id);

  task.setReminderTime(LocalDateTime.now().plusMinutes(minutes));
  task.setStatus(TaskStatus.IN_PROGRESS);

  Task updatedTask = taskRepository.save(task);
  return toResponse(updatedTask);
 }

 // ================= HELPER METHODS =================

 private Task buildTaskFromRequest(CreateTaskRequest request) {
  return Task.builder()
          .title(request.getTitle())
          .description(request.getDescription())
          .reminderTime(request.getReminderTime())
          .status(TaskStatus.PENDING)
          .reminderCount(0)
          .build();
 }

 private Task findTaskById(Long id) {
  return taskRepository.findById(id)
          .orElseThrow(() -> new TaskNotFoundException(id));
 }

 private TaskResponse toResponse(Task task) {
  return TaskResponse.builder()
          .id(task.getId())
          .title(task.getTitle())
          .description(task.getDescription())
          .reminderTime(task.getReminderTime())
          .status(task.getStatus())
          .reminderCount(task.getReminderCount())
          .build();
 }
}
