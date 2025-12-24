package com.example.studentmanagement.controller;

import static org.junit.Assert.*;

import com.example.studentmanagement.model.Student;

import org.junit.Test;

import java.util.ArrayList;

public class StudentControllerTest {
    StudentController studentController = new StudentController();
    @Test
    public void getStudents() {
        studentController.addStudent("01", "mohamed");
        studentController.addStudent("02", "ali");
        int expected = 2;
        int actual = studentController.getStudents().size();
        ArrayList<Student> res = studentController.getStudents();
        assertEquals(expected, actual);
        assertNotNull(res);
    }
    @Test
    public void addStudent() {
        boolean result1 = studentController.addStudent("101", "Ali"); //Adding first time
        boolean result2 = studentController.addStudent("101", "Ali"); //Trying to Add duplicate
        boolean result3 = studentController.addStudent("", ""); //False if its empty
        assertTrue(result1);
        assertFalse(result2);
        assertFalse(result3);
    }

    @Test
    public void deleteStudent() {
        studentController.addStudent("1001", "Ali");
        studentController.deleteStudent("1001");
        int expected = 0;
        int actual = studentController.getStudents().size();
        Object res = studentController.deleteStudent("1003");
        assertEquals(expected, actual);
        assertNull(res);

    }

    @Test
    public void updateStudent() {
        studentController.addStudent("10002", "Ali");
        assertTrue(studentController.updateStudent("10002", "Mohamed"));
        assertFalse(studentController.updateStudent("10003", "A"));
    }
}
