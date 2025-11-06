//=================================================================================================
//Author: Allison DeCarlo
//Date  : 11/09/2025
//Desc  : Student registration system, CRUD application.
//=================================================================================================

package com.example.homework03_program01;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

import java.util.ArrayList;
import java.util.List;

public class AddStudent extends AppCompatActivity {

Button btn_j_add;
Button btn_j_back;
Button btn_j_update;
Button btn_j_back2;
EditText et_j_fname;
EditText et_j_lname;
EditText et_j_email;
EditText et_j_age;
EditText et_j_gpa;
EditText et_j_username;
Spinner sp_j_major;
TextView tv_j_addMajor;
TextView tv_j_error;
TextView tv_j_title;
TextView tv_j_username;
Intent intent_j_mainActivity;
Intent intent_j_addMajor;
ArrayAdapter<String> adapter;

DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_student);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        dbHelper = new DatabaseHelper(this);


        btn_j_add = findViewById(R.id.btn_v_addStudent_add);
        btn_j_back = findViewById(R.id.btn_v_addStudent_back);
        btn_j_back2 = findViewById(R.id.btn_v_addStudent_back2);
        btn_j_update = findViewById(R.id.btn_v_addStudent_update);
        et_j_fname = findViewById(R.id.et_v_addStudent_fname);
        et_j_lname = findViewById(R.id.et_v_addStudent_lname);
        et_j_email = findViewById(R.id.et_v_addStudent_email);
        et_j_age = findViewById(R.id.et_v_addStudent_age);
        et_j_gpa = findViewById(R.id.et_v_addStudent_gpa);
        et_j_username = findViewById(R.id.et_v_addStudent_username);
        sp_j_major = findViewById(R.id.sp_v_addStudent_major);
        tv_j_addMajor = findViewById(R.id.tv_v_addStudent_addMajor);
        tv_j_error = findViewById(R.id.tv_v_addStudent_error);
        tv_j_title = findViewById(R.id.tv_v_addStudent_title);
        tv_j_username = findViewById(R.id.tv_v_addStudent_username);

        intent_j_mainActivity = new Intent(this, MainActivity.class);
        intent_j_addMajor = new Intent(this, AddMajor.class);

        adapter = new ArrayAdapter<>(this, R.layout.spinner_item, dbHelper.getAllMajors());
        sp_j_major.setAdapter(adapter);

        buttonClickListener();

        if (SessionData.fillOutStudentData)
        {
            fillOutTextboxesAndChangeVisibility();
        }
    }

    private void updateStudentData()
    {
        Student s = new Student();
        s.setUsername(SessionData.getSelectedStudent().getUsername());
        s.setFname(et_j_fname.getText().toString());
        s.setLname(et_j_lname.getText().toString());
        s.setGpa(Float.parseFloat(et_j_gpa.getText().toString()));
        s.setAge(Integer.parseInt(et_j_age.getText().toString()));
        s.setEmail(et_j_email.getText().toString());

        String selectedPrefix = sp_j_major.getSelectedItem().toString();
        int majorId = dbHelper.getMajorIdGivenMajorPrefix(selectedPrefix);
        s.setMajorId(majorId);

        dbHelper.updateStudentInDB(s);

    }


    private void fillOutTextboxesAndChangeVisibility()
    {
        String username = SessionData.getSelectedStudent().getUsername();
        dbHelper.getAllStudentDataGivenUsername(username);

        //et_j_username.setText(SessionData.getSelectedStudent().getUsername());
        et_j_username.setVisibility(View.INVISIBLE);
        tv_j_username.setVisibility(View.INVISIBLE);
        btn_j_update.setVisibility(View.VISIBLE);
        btn_j_back2.setVisibility(View.VISIBLE);
        btn_j_back.setVisibility(View.INVISIBLE);
        btn_j_add.setVisibility(View.INVISIBLE);
        tv_j_title.setText("Update " + SessionData.getSelectedStudent().getUsername() + "'s Info");
        et_j_fname.setText(SessionData.getSelectedStudent().getFname());
        et_j_lname.setText(SessionData.getSelectedStudent().getLname());
        et_j_email.setText(SessionData.getSelectedStudent().getEmail());
        et_j_gpa.setText(String.valueOf(SessionData.getSelectedStudent().getGpa()));
        et_j_age.setText(String.valueOf(SessionData.getSelectedStudent().getAge()));

        int majorId = SessionData.getSelectedStudent().getMajorId();
        String majorPrefix = dbHelper.getMajorPrefixGivenMajorId(majorId);

        int position = -1;
        //check all spinner items and see if it equals our major prefix
        for (int i = 0; i < adapter.getCount(); i++)
        {
            String item = adapter.getItem(i);
            if (item != null && item.equals(majorPrefix))
            {
                //set position to the one where it equals ours
                position = i;
                break;
            }
        }
        //only select a valid item, 0 and up!
       if (position >= 0)
       {
            sp_j_major.setSelection(position);
       }



    }

    private int errorChecking()
    {
        //1 - no error
        //2 - not all text boxes filled
        //3 - username already exists

        if (et_j_age.getText().toString().isEmpty() || et_j_email.getText().toString().isEmpty() || et_j_gpa.getText().toString().isEmpty() || et_j_fname.getText().toString().isEmpty() || et_j_lname.getText().toString().isEmpty() || et_j_username.getText().toString().isEmpty())
        {
            return 2;
        }
        if (dbHelper.usernameExists(et_j_username.getText().toString()))
        {
            return 3;
        }

        return 1;

    }

    private void buttonClickListener()
    {
        btn_j_add.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                int error = errorChecking();
                if (error == 1)
                {
                    if (tv_j_error.getVisibility() == View.VISIBLE)
                    {
                        tv_j_error.setVisibility(View.INVISIBLE);
                    }
                    Student student = new Student();
                    student.setUsername(et_j_username.getText().toString());
                    student.setFname(et_j_fname.getText().toString());
                    student.setLname(et_j_lname.getText().toString());
                    student.setGpa(Float.parseFloat(et_j_gpa.getText().toString()));
                    student.setAge(Integer.parseInt(et_j_age.getText().toString()));
                    student.setEmail(et_j_email.getText().toString());

                    //student.setMajor(sp_j_major.getSelectedItem().toString());

                    String selectedPrefix = sp_j_major.getSelectedItem().toString();
                    int majorId = dbHelper.getMajorIdGivenMajorPrefix(selectedPrefix);
                    student.setMajorId(majorId);

                    dbHelper.addStudentToDB(student);

                    //clear text boxes
                    et_j_age.getText().clear();
                    et_j_email.getText().clear();
                    et_j_fname.getText().clear();
                    et_j_lname.getText().clear();
                    et_j_gpa.getText().clear();
                    et_j_username.getText().clear();
                    sp_j_major.setSelection(0);
                    //startActivity(intent_j_mainActivity);
                }
                else if (error == 2)
                {
                    tv_j_error.setVisibility(View.VISIBLE);
                    tv_j_error.setText("ERROR: Not all textboxes filled!");
                }
                else if (error == 3)
                {
                    tv_j_error.setVisibility(View.VISIBLE);
                    tv_j_error.setText("ERROR: Username already exists!");
                }

            }
        });

        btn_j_back.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(intent_j_mainActivity);
            }
        });

        btn_j_update.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Log.d("ADDSTUDENT: ", "User wants to UPDATE");

                if (et_j_age.getText().toString().isEmpty() || et_j_email.getText().toString().isEmpty() || et_j_gpa.getText().toString().isEmpty() || et_j_fname.getText().toString().isEmpty() || et_j_lname.getText().toString().isEmpty())
                {
                    tv_j_error.setVisibility(View.VISIBLE);
                    tv_j_error.setText("ERROR: Not all textboxes filled!");
                }
                else
                {
                    updateStudentData();
                    startActivity(new Intent(AddStudent.this, StudentDetails.class));
                }

            }
        });

        btn_j_back2.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(AddStudent.this, StudentDetails.class));
            }
        });

        //for adding a major
        tv_j_addMajor.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(intent_j_addMajor);
            }
        });
    }

}