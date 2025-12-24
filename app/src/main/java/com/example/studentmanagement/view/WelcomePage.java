package com.example.studentmanagement.view;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;

import com.example.studentmanagement.R;
import com.example.studentmanagement.listener.Listener;
public class WelcomePage extends Fragment {
    Listener listener = new Listener();
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_welcome_page, container, false);
        View btnEnter = view.findViewById(R.id.btnEnter);
        final EditText idInput = view.findViewById(R.id.textId);
        final EditText passInput = view.findViewById(R.id.textPass);
        btnEnter.setOnClickListener(v -> {
            String id = idInput.getText().toString();
            String pass = passInput.getText().toString();

            // Use .equals() for string comparison
            if (listener.validateLogin(id, pass)) {
                if (getActivity() instanceof MainActivity) {
                    ((MainActivity) getActivity()).loadFragment(new StudentList());
                }
            }
            else{
                Toast.makeText(getContext(), "Invalid ID or Password", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }
}