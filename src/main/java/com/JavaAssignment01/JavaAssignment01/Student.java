package com.JavaAssignment01.JavaAssignment01;

public class Student {

    Course course;

    //Course constructor
    public Student(Course course) {
        this.course = course;
    }


    public void startLearning(){
        course.displayCourse();
        System.out.println("Student has started learning.\n");
    }
}
