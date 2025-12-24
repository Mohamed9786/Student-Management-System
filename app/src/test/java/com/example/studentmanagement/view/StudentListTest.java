package com.example.studentmanagement.view;

import static org.junit.Assert.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.recyclerview.widget.RecyclerView;

import com.example.studentmanagement.R;
import com.example.studentmanagement.adapter.RecyclerViewInterface;

import org.junit.Test;
import org.mockito.Mock;

public class StudentListTest {
    @Mock
    private Button mockBtn;
    @Mock private EditText mockID;
    @Mock private EditText mockPass;
    @Mock private LayoutInflater mockInflater;
    @Mock private View mockView;
    @Mock private ViewGroup mockViewGroup;
    @Mock private RecyclerView recyclerView;
    @Mock private Bundle mockBundle;
    @Test
    public void onItemClick() {
        StudentList studentList = new StudentList();
        mockInflater = mock(LayoutInflater.class);
        mockViewGroup = mock(ViewGroup.class);
        mockBundle = mock(Bundle.class);
        when(mockInflater.inflate(anyInt(), any(ViewGroup.class), anyBoolean())).thenReturn(mockView);
        when(mockView.findViewById(R.id.floatingActionButton)).thenReturn(mockBtn);
        when(mockView.findViewById(R.id.stdList)).thenReturn(recyclerView);
        //when(mockView.findViewById(R.id.textPass)).thenReturn(mockPass);
        View result = studentList.onCreateView(mockInflater, mockViewGroup, mockBundle);
        assertNotNull(result);
    }
}