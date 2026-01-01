
package com.example.taskreminder.notification;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.stereotype.Service;
@Service
@RequiredArgsConstructor
public class EmailService {
 private final JavaMailSender sender;
 public void send(String to,String subject,String body){
  SimpleMailMessage msg=new SimpleMailMessage();
  msg.setTo(to); msg.setSubject(subject); msg.setText(body);
  sender.send(msg);
 }
}
