package com.example.studentmanagement.view;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;
import org.junit.Test;

import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import org.junit.Before;
import org.junit.Test;
import com.example.studentmanagement.listener.Listener;
import android.view.View;
import com.example.studentmanagement.R;
@RunWith(MockitoJUnitRunner.class)
public class WelcomePageTest {
    @Mock private Button mockBtn;
    @Mock private EditText mockID;
    @Mock private EditText mockPass;
    @Mock private LayoutInflater mockInflater;
    @Mock private View mockView;

    @Mock
    private ViewGroup mockViewGroup;

    @Mock
    private Bundle mockBundle;

    @Test
    public void onCreateView() {
//        boolean correctCredential = listener.validateLogin("ali", "123");
//        boolean wrongCredential = listener.validateLogin("Ali", "1234");
//        assertTrue(correctCredential);
//        assertFalse(wrongCredential);
        WelcomePage welcomePage= new WelcomePage();
        mockInflater = mock(LayoutInflater.class);
        mockViewGroup = mock(ViewGroup.class);
        mockBundle = mock(Bundle.class);
        when(mockInflater.inflate(anyInt(), any(ViewGroup.class), anyBoolean())).thenReturn(mockView);
        when(mockView.findViewById(R.id.btnEnter)).thenReturn(mockBtn);
        when(mockView.findViewById(R.id.textId)).thenReturn(mockID);
        when(mockView.findViewById(R.id.textPass)).thenReturn(mockPass);
        View result = welcomePage.onCreateView(mockInflater, mockViewGroup, mockBundle);
        assertNotNull(result);
    }
}