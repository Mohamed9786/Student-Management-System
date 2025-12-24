package com.example.studentmanagement.controller;

import com.example.studentmanagement.model.Student;
import java.util.ArrayList;

public class StudentController {
    private static ArrayList<Student> students = new ArrayList<>();

    public StudentController() {

    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public boolean addStudent(String id, String name) {
        for (Student s : students) {
            if (s.getId().equals(id) || (id.isEmpty() || name.isEmpty())){
                return false;
            }
        }
        students.add(new Student(id, name));
        return true;
    }

    public Object deleteStudent(String id) {
        students.removeIf(student -> student.getId().equals(id));
        return null;
    }

    public boolean updateStudent(String id, String name) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)) {
                students.set(i, new Student(id, name));
                return true;
            }
        }
        return false;
    }
}
