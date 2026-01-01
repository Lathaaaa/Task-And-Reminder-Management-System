
package com.example.taskreminder.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;
import com.example.taskreminder.entity.Task;
import com.example.taskreminder.enums.TaskStatus;
public interface TaskRepository extends JpaRepository<Task,Long> {
 List<Task> findByReminderTimeBeforeAndStatusNot(LocalDateTime time, TaskStatus status);
}
