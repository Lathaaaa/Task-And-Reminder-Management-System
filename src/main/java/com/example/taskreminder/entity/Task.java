
package com.example.taskreminder.entity;


import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import com.example.taskreminder.enums.TaskStatus;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Task {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 private String title;

 private String description;

 private LocalDateTime reminderTime;

 @Enumerated(EnumType.STRING)
 private TaskStatus status;

 private int reminderCount;
}
