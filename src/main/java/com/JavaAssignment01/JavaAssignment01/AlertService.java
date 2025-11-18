package com.JavaAssignment01.JavaAssignment01;

public class AlertService {
    INotifier notifier;

    //INotifier constructor
    public AlertService(INotifier notifier){
        this.notifier = notifier;
    }

    public void alertUser(){
        notifier.send("System update available!");
    }
}
