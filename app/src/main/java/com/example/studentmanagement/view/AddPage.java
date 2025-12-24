package com.example.studentmanagement.view;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.example.studentmanagement.R;
import com.example.studentmanagement.controller.StudentController;
import com.example.studentmanagement.listener.Listener;

public class AddPage extends DialogFragment {
    private StudentController controller;
    private Listener listener = new Listener();

    private EditText etId, etName;


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if (getDialog() != null && getDialog().getWindow() != null) {
            getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }
        return inflater.inflate(R.layout.fragment_add_page, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        controller = new StudentController();
        etId = view.findViewById(R.id.etId);
        etName = view.findViewById(R.id.etName);
        Button btnSave = view.findViewById(R.id.btnSaveStudent);

        btnSave.setOnClickListener(v -> {
            String id = etId.getText().toString().trim();
            String name = etName.getText().toString().trim();

            if (listener.fieldCheck(id, name)) {
                Toast.makeText(getContext(), "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }
            boolean isAdded = listener.addListener(id, name);
            if (isAdded) {
                Toast.makeText(getContext(), "Student added!", Toast.LENGTH_SHORT).show();

                dismiss();
            } else {
                Toast.makeText(getContext(), "Error: ID already exists!", Toast.LENGTH_LONG).show();
            }
        });
    }
}