
package com.example.taskreminder.notification;
import org.springframework.stereotype.Service;
@Service
public class SmsService {
 public void send(String msg){
  System.out.println("📱 SMS: "+msg);
 }
}
