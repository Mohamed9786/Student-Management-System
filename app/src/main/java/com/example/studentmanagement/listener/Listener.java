package com.example.studentmanagement.listener;
import android.view.View;
import android.widget.Toast;

import com.example.studentmanagement.controller.StudentController;
import com.example.studentmanagement.model.Student;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class Listener extends Fragment{
    private StudentController controller = new StudentController();
    public boolean validateLogin(String id, String pass){
        if (id.equals("ali") && pass.equals("123")){
            return true;
        }
        return false;
        }

    public boolean fieldCheck(String id, String name){
        if (id.isEmpty() || name.isEmpty()){
            return true;
        }
        return false;
    }
    public boolean addListener(String id, String name){
        return controller.addStudent(id, name);

    }
}

