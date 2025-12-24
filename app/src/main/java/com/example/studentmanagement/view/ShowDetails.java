package com.example.studentmanagement.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import com.example.studentmanagement.R;
import com.example.studentmanagement.controller.StudentController;
import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.listener.Listener;
public class ShowDetails extends Fragment {

    private Student student;
    private StudentController controller;
    private Listener listener = new Listener();

    public ShowDetails() { this.controller = new StudentController(); }
    public void setController(StudentController controller) {
        this.controller = controller;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_show_details, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        controller = new StudentController();

        TextView tvId = view.findViewById(R.id.showStudentId);
        TextView tvName = view.findViewById(R.id.showStudentName);
        Button btnDelete = view.findViewById(R.id.btnDelete);
        Button btnUpdate = view.findViewById(R.id.btnUpdate);

        if (getArguments() != null) {
            student = getArguments().getParcelable("student_data");
            tvId.setText("ID: " + student.getId());
            tvName.setText("Name: " + student.getName());
        }

        btnDelete.setOnClickListener(v -> {
            controller.deleteStudent(student.getId());
            Toast.makeText(getContext(), "Deleted", Toast.LENGTH_SHORT).show();
            getParentFragmentManager().popBackStack();
        });

        btnUpdate.setOnClickListener(v -> showUpdateDialog(tvName));
    }

    private void showUpdateDialog(TextView nameDisplay) {
        EditText editText = new EditText(getContext());
        editText.setText(student.getName());

        new AlertDialog.Builder(getContext())
                .setTitle("Update Name")
                .setView(editText)
                .setPositiveButton("Save", (dialog, which) -> {
                    String newName = editText.getText().toString();
                    controller.updateStudent(student.getId(), newName);
                    nameDisplay.setText("Name: " + newName);
                    Toast.makeText(getContext(), "Updated", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}