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
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    Button btn_j_addStudent;
    Button btn_j_search;
    ListView lv_j_students;
    Intent intent_j_addStudent;
    DatabaseHelper dbHelper;
    StudentListAdapter slAdapter;
    static private ArrayList<Student> listOfStudents;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });




        SessionData.fillOutStudentData = false;
        btn_j_addStudent = findViewById(R.id.btn_v_addStudent);
        btn_j_search = findViewById(R.id.btn_v_addStudent_search);
        lv_j_students = findViewById(R.id.lv_v_students);
        intent_j_addStudent = new Intent(this, AddStudent.class);

        dbHelper = new DatabaseHelper(this);


        //initialize all of the tables with dummy data
        //there is logic in this function to ensure this is not done more than once.
        dbHelper.initAllTables();

        listOfStudents = new ArrayList<>();


        buttonClickListener();
        checkTableRecordCount();
        fillListView();
    }

    private void fillListView()
    {
        listOfStudents = dbHelper.getAllStudents();

        slAdapter = new StudentListAdapter(this, listOfStudents);
        lv_j_students.setAdapter(slAdapter);
    }


    public void buttonClickListener()
    {
        btn_j_search.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(MainActivity.this, SearchStudent.class));
            }
        });
        btn_j_addStudent.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                SessionData.fillOutStudentData = false;
                startActivity(new Intent(MainActivity.this, AddStudent.class));
            }
        });

        lv_j_students.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener()
        {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id)
            {
                //Log.d("MAIN: ", "user wants to DELETE " + listOfStudents.get(position).getFname());
                dbHelper.deleteStudentFromDB(listOfStudents.get(position).getUsername());
                listOfStudents.remove(position);
                slAdapter.notifyDataSetChanged();
                return true;
            }
        });

        lv_j_students.setOnItemClickListener(new AdapterView.OnItemClickListener()
        {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id)
            {
                Student studentSelected = listOfStudents.get(position);
                SessionData.setSelectedStudent(studentSelected);
                SessionData.fillOutStudentData = true;
                startActivity(new Intent(MainActivity.this, StudentDetails.class));
            }
        });
    }

    private void checkTableRecordCount()
    {
        //Log.d("Students Record Count: ", dbHelper.countRecordsFromTable(dbHelper.getMajorsTableName()) + "");
        //Log.d("Majors Record Count: ", dbHelper.countRecordsFromTable(dbHelper.getStudentsTableName()) + "");
    }

}


