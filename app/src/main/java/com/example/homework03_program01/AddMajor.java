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
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddMajor extends AppCompatActivity {

    Button btn_j_add;
    Button btn_j_back;
    EditText et_j_major;
    EditText et_j_majorPrefix;
    Intent intent_j_addStudent;
    TextView tv_j_error;
    DatabaseHelper dbHelper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_major);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dbHelper = new DatabaseHelper(this);

        btn_j_add = findViewById(R.id.btn_v_addMajor_add);
        btn_j_back = findViewById(R.id.btn_v_addMajor_back);
        et_j_major = findViewById(R.id.et_v_addMajor_major);
        et_j_majorPrefix = findViewById(R.id.et_v_addMajor_majorPrefix);
        tv_j_error = findViewById(R.id.tv_v_addMajor_error);

        intent_j_addStudent = new Intent(this, AddStudent.class);

        buttonClickListener();
    }

    private int errorChecking()
    {
        //1 - no error
        //2 - not all text boxes filled
        //3 - student already exists

        if (et_j_major.getText().toString().isEmpty() || et_j_majorPrefix.getText().toString().isEmpty())
        {
            return 2;
        }

        //get rid of white space, go to all lowercase
        String majorName = et_j_major.getText().toString().replaceAll("\\s+", "").toLowerCase();
        String majorPrefix = et_j_majorPrefix.getText().toString().replaceAll("\\s+", "").toLowerCase();

        Log.d("Major data: ", majorName + " " + majorPrefix);

        if (dbHelper.majorExists(majorName) || dbHelper.majorPrefixExists(majorPrefix))
        {
            return 3;
        }

        return 1;

    }


    private void buttonClickListener()
    {
        btn_j_back.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(intent_j_addStudent);
            }
        });

        btn_j_add.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                int errorNum = errorChecking();

                if (errorNum == 1)
                {
                    if (tv_j_error.getVisibility() == View.VISIBLE)
                    {
                        tv_j_error.setVisibility(View.INVISIBLE);
                    }

                    Major m = new Major();
                    m.setMajorName(et_j_major.getText().toString());
                    m.setMajorPrefix(et_j_majorPrefix.getText().toString());

                    dbHelper.addMajorToDB(m);

                    //add the new major
                    startActivity(intent_j_addStudent);
                }
                if (errorNum == 2)
                {
                    tv_j_error.setVisibility(View.VISIBLE);
                    tv_j_error.setText("ERROR: Not all textboxes filled!");
                }
                else if (errorNum == 3)
                {
                    tv_j_error.setVisibility(View.VISIBLE);
                    tv_j_error.setText("ERROR: Major already exists!");
                }

            }
        });
    }

}