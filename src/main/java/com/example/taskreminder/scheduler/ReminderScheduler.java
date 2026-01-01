
package com.example.taskreminder.scheduler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.scheduling.annotation.Scheduled;
import java.time.LocalDateTime;
import com.example.taskreminder.repository.TaskRepository;
import com.example.taskreminder.enums.TaskStatus;
@Component
@RequiredArgsConstructor
public class ReminderScheduler {
 private final TaskRepository repo;
 private final com.example.taskreminder.notification.EmailService email;
 private final com.example.taskreminder.notification.SmsService sms;
 @Scheduled(fixedRate=60000)
 public void check(){
  repo.findByReminderTimeBeforeAndStatusNot(LocalDateTime.now(),TaskStatus.COMPLETED)
   .forEach(t->{
    if(t.getReminderCount()==0)
      email.send("yourmail@gmail.com","Reminder",t.getTitle());
    else if(t.getReminderCount()==1){
      email.send("yourmail@gmail.com","Reminder",t.getTitle());
      sms.send(t.getTitle());
    } else t.setStatus(TaskStatus.CRITICAL);
    t.setReminderCount(t.getReminderCount()+1);
    repo.save(t);
   });
 }
}
