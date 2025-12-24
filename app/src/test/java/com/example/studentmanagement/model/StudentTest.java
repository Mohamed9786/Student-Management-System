package com.example.studentmanagement.model;

import static org.junit.Assert.*;

import org.junit.Test;

public class StudentTest {
    Student student = new Student("101", "ali");
    @Test
    public void describeContents() {
        int result = student.describeContents();
        assertEquals(0, result);
    }
}