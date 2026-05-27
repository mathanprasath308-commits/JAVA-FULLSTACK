package com.eduhub.eduhub_backend.Component;

import org.springframework.stereotype.Component;

@Component
public class Student {
    private int id;
    private String FirstName;
    private String LastName;

    public Student() {

    }

    public Student(int id, String FirstName, String LastName) {
        this.id = id;
        this.FirstName = FirstName;
        this.LastName = LastName;
    }

    public int getId() {
        return id;
    }

    public void setId() {
        this.id = id;
    }

    public String gatFirstName() {
        return FirstName;
    }
    public void setFirstName(String FirstName) {
        this.FirstName = FirstName;
    }
    public String gatLastName() {
        return LastName;
    }
    public void setLastName(String LastName) {
        this.LastName = LastName;
    }
}