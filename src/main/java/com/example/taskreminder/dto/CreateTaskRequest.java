package com.example.taskreminder.dto;



import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class CreateTaskRequest {

    private String title;
    private String description;
    private LocalDateTime reminderTime;
}
