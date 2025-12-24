package com.example.studentmanagement.view;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.studentmanagement.R;
import com.example.studentmanagement.adapter.RecyclerViewInterface;
import com.example.studentmanagement.adapter.StudentAdapter;
import com.example.studentmanagement.controller.StudentController;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class StudentList extends Fragment implements RecyclerViewInterface {
    private StudentController controller;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_student_list, container, false);

        FloatingActionButton btnAction = view.findViewById(R.id.floatingActionButton);
        btnAction.setOnClickListener(view1 -> {
            AddPage addPage = new AddPage();
            addPage.show(getChildFragmentManager(), "AddStudentTag");
        });

        controller = new StudentController();

        RecyclerView recyclerView = view.findViewById(R.id.stdList);

        StudentAdapter adapter = new StudentAdapter(controller.getStudents(), this);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);

        return view;
    }

    @Override
    public void onItemClick(int position) {
        if (getActivity() instanceof MainActivity) {
            com.example.studentmanagement.model.Student selectedStudent = controller.getStudents().get(position);

            ShowDetails showDetailsFragment = new ShowDetails();
            Bundle bundle = new Bundle();

            bundle.putParcelable("student_data", selectedStudent);
            showDetailsFragment.setArguments(bundle);

            ((MainActivity) getActivity()).loadFragment(showDetailsFragment);
        }
    }
}