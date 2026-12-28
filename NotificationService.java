package Abstraction;
// Eyiram Kofi Ashiagbor
// 22470134
// Question 4

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private final List<Notification> notifications = new ArrayList<>();

    public void add(Notification n) {
        notifications.add(n);
    }

    public double sendAll() {
        double total = 0.0;
        for (int i = 0; i < notifications.size(); i++) {
            Notification current = notifications.get(i);
            System.out.println(current.send());
            if(current.isValidRecipient()){
                total = total + current.getCost();
            }
        }
        return total;
    }

    public void scheduleAll(String dateTime) {
        for (int i = 0; i < notifications.size(); i++) {
            Notification current = notifications.get(i);
            if(!current.isValidRecipient()){
                System.out.println(current.getChannel() + " to " + current.getRecipient() + " skipped: invalid recipient");
            }  else if(current instanceof Schedulable s){
                System.out.println(s.schedule(dateTime));
            }  else{
                System.out.println(current.getChannel() + " to " + current.getRecipient() + " cannot be scheduled");
            }
        }
    }
}
