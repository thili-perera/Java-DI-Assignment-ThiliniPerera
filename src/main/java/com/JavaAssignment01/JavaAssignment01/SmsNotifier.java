package com.JavaAssignment01.JavaAssignment01;

public class SmsNotifier implements INotifier {
    @Override
    public void send(String message){
        System.out.println("Sending SMS: " + message);
    }
}
