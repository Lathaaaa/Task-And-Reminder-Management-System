package com.example.taskreminder.dto;


import com.example.taskreminder.enums.TaskStatus;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class TaskResponse {

    private Long id;
    private String title;
    private String description;
    private LocalDateTime reminderTime;
    private TaskStatus status;
    private int reminderCount;
}

