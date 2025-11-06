//=================================================================================================
//Author: Allison DeCarlo
//Date  : 11/09/2025
//Desc  : Student registration system, CRUD application.
//=================================================================================================

package com.example.homework03_program01;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class StudentDetails extends AppCompatActivity {

    TextView tv_j_fname;
    TextView tv_j_lname;
    TextView tv_j_email;
    TextView tv_j_age;
    TextView tv_j_gpa;
    TextView tv_j_major;
    TextView tv_j_username;
    Button btn_j_back;
    Button btn_j_update;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_student_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dbHelper = new DatabaseHelper(this);

        tv_j_fname = findViewById(R.id.tv_v_details_fname);
        tv_j_lname = findViewById(R.id.tv_v_details_lname);
        tv_j_age = findViewById(R.id.tv_v_details_age);
        tv_j_gpa = findViewById(R.id.tv_v_details_gpa);
        tv_j_email = findViewById(R.id.tv_v_details_email);
        tv_j_major = findViewById(R.id.tv_v_details_major);
        tv_j_username = findViewById(R.id.tv_v_details_username);
        btn_j_back = findViewById(R.id.btn_v_details_back);
        btn_j_update = findViewById(R.id.btn_v_details_update);


        setData();
        buttonClickListener();
    }

    private void setData()
    {
        String username = SessionData.getSelectedStudent().getUsername();
        dbHelper.getAllStudentDataGivenUsername(username);
        String majorName = dbHelper.getMajorNameGivenMajorId(SessionData.getSelectedStudent().getMajorId());

        tv_j_fname.setText(SessionData.getSelectedStudent().getFname());
        tv_j_lname.setText(SessionData.getSelectedStudent().getLname());
        tv_j_age.setText(String.valueOf(SessionData.getSelectedStudent().getAge()));
        tv_j_gpa.setText(String.valueOf(SessionData.getSelectedStudent().getGpa()));
        tv_j_email.setText(SessionData.getSelectedStudent().getEmail());
        tv_j_major.setText(majorName);
        tv_j_username.setText(SessionData.getSelectedStudent().getUsername() + "'s Info");
    }

    private void buttonClickListener()
    {
        btn_j_back.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(StudentDetails.this, MainActivity.class));
            }
        });

        btn_j_update.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(StudentDetails.this, AddStudent.class));
            }
        });
    }
}