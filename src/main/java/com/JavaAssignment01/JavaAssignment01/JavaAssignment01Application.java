package com.JavaAssignment01.JavaAssignment01;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JavaAssignment01Application {

	public static void main(String[] args) {

        SpringApplication.run(JavaAssignment01Application.class, args);

        // student
        Course course = new Course();
        Student student = new Student(course);
        student.startLearning();


        //email notification
        INotifier emailNotifier = new EmailNotifier();
        AlertService emailAlert = new AlertService(emailNotifier);
        emailAlert.alertUser();

        //sms notification
        INotifier smsNotifier = new SmsNotifier();
        AlertService smsAlert = new AlertService(smsNotifier);
        smsAlert.alertUser();

	}

}
