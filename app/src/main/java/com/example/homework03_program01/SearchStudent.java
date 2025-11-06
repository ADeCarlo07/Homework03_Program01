//=================================================================================================
//Author: Allison DeCarlo
//Date  : 11/09/2025
//Desc  : Student registration system, CRUD application.
//=================================================================================================

package com.example.homework03_program01;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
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

import java.util.ArrayList;
import java.util.Arrays;

public class SearchStudent extends AppCompatActivity {

    TextView tv_j_clear;
    TextView tv_j_error;
    EditText et_j_fname;
    EditText et_j_lname;
    EditText et_j_email;
    EditText et_j_age;
    EditText et_j_minGpa;
    EditText et_j_maxGpa;
    EditText et_j_username;
    Spinner sp_j_major;
    Spinner sp_j_sign;
    Button btn_j_back;
    Button btn_j_search;
    ListView lv_j_students;

    StudentSearchListAdapter sslAdapter;
    static private ArrayList<Student> listOfStudents;
    ArrayAdapter<String> adapter;

    //Unicode is used here. u2265 is >= and u2264 is <=
    String[] operators = {">", "<", "\u2265", "\u2264"};
    ArrayAdapter<String> operatorAdapter;
    DatabaseHelper dbHelper;
    Context context;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_search_student);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        context = this;

        dbHelper = new DatabaseHelper(this);



        tv_j_clear = findViewById(R.id.tv_v_search_clear);
        tv_j_error = findViewById(R.id.tv_v_search_error);
        et_j_fname = findViewById(R.id.et_v_search_fname);
        et_j_lname = findViewById(R.id.et_v_search_lname);
        et_j_age = findViewById(R.id.et_v_search_age);
        et_j_minGpa = findViewById(R.id.et_v_search_minGpa);
        et_j_maxGpa = findViewById(R.id.et_v_search_maxGpa);
        et_j_username = findViewById(R.id.et_v_search_username);
        et_j_email = findViewById(R.id.et_v_search_email);
        sp_j_major = findViewById(R.id.sp_v_search_majors);
        sp_j_sign = findViewById(R.id.sp_v_search_sign);
        lv_j_students = findViewById(R.id.lv_v_search_students);
        btn_j_back = findViewById(R.id.btn_v_search_back);
        btn_j_search = findViewById(R.id.btn_v_search_search);

        adapter = new ArrayAdapter<>(this, R.layout.spinner_item, dbHelper.getAllMajorsForSearch());
        sp_j_major.setAdapter(adapter);

        operatorAdapter = new ArrayAdapter<>(this, R.layout.spinner_item, operators);
        sp_j_sign.setAdapter(operatorAdapter);

        listOfStudents = new ArrayList<>();

        //TEST:
        //dbHelper.searchForStudent("","","","","<",0,0,1,3);

        buttonClickListener();
        fillOutStudentList();
    }

    private void fillOutStudentList()
    {
        listOfStudents = dbHelper.getAllStudentsSearch();

        sslAdapter = new StudentSearchListAdapter(this, listOfStudents);
        lv_j_students.setAdapter(sslAdapter);
    }

    private int errorCatch(float minGpa, float maxGpa)
    {
        //2 - error, min is more than max
        //1 - no error

        if (minGpa >= maxGpa)
        {
            return 2;
        }

        return 1;
    }


    private void buttonClickListener()
    {
        tv_j_clear.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if (tv_j_error.getVisibility() == View.VISIBLE)
                {
                    tv_j_error.setVisibility(View.INVISIBLE);
                }
                et_j_age.getText().clear();
                et_j_email.getText().clear();
                et_j_fname.getText().clear();
                et_j_lname.getText().clear();
                et_j_minGpa.getText().clear();
                et_j_maxGpa.getText().clear();
                et_j_username.getText().clear();
                sp_j_major.setSelection(0);
                sp_j_sign.setSelection(0);

                fillOutStudentList();
            }
        });

        btn_j_back.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(SearchStudent.this, MainActivity.class));
            }
        });

        btn_j_search.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                //This is being done because when reading an empty string it
                //returns "", so parsing it would result in an error
                //I want to make sure if it is empty, age is -1 and my database will then
                //know that the user did not input anything.
                //I don't do this will min and max GPA because I had a different way of
                //error checking with them :)
                String ageInput = et_j_age.getText().toString();
                int age = -1;

                if (!ageInput.isEmpty()) {
                    age = Integer.parseInt(ageInput);
                }


                int majorId = -1;
                if (!sp_j_major.getSelectedItem().toString().isEmpty())
                {
                    majorId = dbHelper.getMajorIdGivenMajorPrefix(sp_j_major.getSelectedItem().toString());
                }

                //If there is no input from gpa, I don't want to do the error checking
                if (et_j_minGpa.getText().toString().isEmpty() && et_j_maxGpa.getText().toString().isEmpty())
                {
                    if (tv_j_error.getVisibility() == View.VISIBLE)
                    {
                        tv_j_error.setVisibility(View.INVISIBLE);
                    }

                    String operator = sp_j_sign.getSelectedItem().toString();

                    ArrayList<Student> newListOfStudents = dbHelper.searchForStudent(et_j_fname.getText().toString(), et_j_lname.getText().toString(), et_j_email.getText().toString(), et_j_username.getText().toString(), operator, age, majorId, -1, -1);
                    listOfStudents = newListOfStudents;

                    sslAdapter = new StudentSearchListAdapter(context, newListOfStudents);
                    lv_j_students.setAdapter(sslAdapter);


                }
                else if (et_j_minGpa.getText().toString().isEmpty() && !et_j_maxGpa.getText().toString().isEmpty() || !et_j_minGpa.getText().toString().isEmpty() && et_j_maxGpa.getText().toString().isEmpty())
                {
                    tv_j_error.setVisibility(View.VISIBLE);
                    tv_j_error.setText("ERROR: To search with GPA, fill min AND max");
                }
                else
                {
                    //I am using a try/catch because..
                    //1. Without it, when user was pressing search occasionally nothing would
                    //happen. This could be because of an input error since there is already
                    //error checking for empty spaces and if min is greater than max
                    //2. This allows the system to attempt to do this, and if something goes
                    //wrong there is a visual effect to the user, so it doesn't seem like
                    //the button doesn't do anything

                    try
                    {
                        float minGpa = Float.parseFloat(et_j_minGpa.getText().toString());
                        float maxGpa = Float.parseFloat(et_j_maxGpa.getText().toString());

                        int errorNum = errorCatch(minGpa, maxGpa);

                        if (errorNum == 2)
                        {
                            tv_j_error.setVisibility(View.VISIBLE);
                            tv_j_error.setText("ERROR: Min GPA is greater than Max");
                        }
                        else
                        {

                            if (tv_j_error.getVisibility() == View.VISIBLE)
                            {
                                tv_j_error.setVisibility(View.INVISIBLE);
                            }

                            String operator = sp_j_sign.getSelectedItem().toString();
                            ArrayList<Student> newListOfStudents = dbHelper.searchForStudent(et_j_fname.getText().toString(), et_j_lname.getText().toString(), et_j_email.getText().toString(), et_j_username.getText().toString(), operator, age, majorId, minGpa, maxGpa);

                            listOfStudents = newListOfStudents;
                            sslAdapter = new StudentSearchListAdapter(context, newListOfStudents);
                            lv_j_students.setAdapter(sslAdapter);
                        }
                    }
                    catch (NumberFormatException e)
                    {
                        tv_j_error.setVisibility(View.VISIBLE);
                        tv_j_error.setText("ERROR: GPA must be a valid number");
                    }

                }


            }
        });
    }
}