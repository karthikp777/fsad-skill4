package com.klu.springcore_studentSkill4;

public class Course {

    private String courseName;
    private int duration;

    // Constructor Injection
    public Course(String courseName, int duration) {
        this.courseName = courseName;
        this.duration = duration;
    }

    @Override
    public String toString() {
        return courseName + " (" + duration + " months)";
    }
}