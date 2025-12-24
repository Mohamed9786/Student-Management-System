package com.example.studentmanagement.adapter;

import static org.junit.Assert.*;

import com.example.studentmanagement.controller.StudentController;
import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.adapter.RecyclerViewInterface;
import static org.mockito.Mockito.*;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.ArgumentCaptor;
import org.mockito.junit.MockitoJUnitRunner;
import org.junit.Test;
import org.mockito.Mock;
import org.junit.runner.RunWith;

import java.util.ArrayList;
@RunWith(MockitoJUnitRunner.class)
public class StudentAdapterTest {
    @Mock
    StudentController mockController;
    @Mock
    RecyclerViewInterface mockrecyclerViewInterface;

    @Test
    public void getItemCount() {
        ArrayList<Student> mockStudents = new ArrayList<>();
        mockStudents.add(new Student("101", "ali"));
        mockStudents.add(new Student("102","mohamed"));
        when(mockController.getStudents()).thenReturn(mockStudents);
        StudentAdapter adapter = new StudentAdapter(mockController.getStudents(), mockrecyclerViewInterface);
        assertEquals(2, adapter.getItemCount());
    }
}