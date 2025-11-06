//=================================================================================================
//Author: Allison DeCarlo
//Date  : 11/09/2025
//Desc  : Student registration system, CRUD application.
//=================================================================================================

package com.example.homework03_program01;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class StudentListAdapter extends BaseAdapter
{
    Context context;
    ArrayList<Student> listOfStudents;
    TextView tv_j_fname;
    TextView tv_j_lname;
    TextView tv_j_username;
    public StudentListAdapter(Context c, ArrayList<Student> ls)
    {
        context = c;
        listOfStudents = ls;
    }

    @Override
    public int getCount()
    {
        return listOfStudents.size();
    }

    @Override
    public Object getItem(int position)
    {
        return listOfStudents.get(position);
    }

    @Override
    public long getItemId(int position)
    {
        return position;
    }

    @Override
    public View getView(int position, View view, ViewGroup parent)
    {
        if (view == null)
        {
            LayoutInflater mInflater = (LayoutInflater) context.getSystemService(MainActivity.LAYOUT_INFLATER_SERVICE);
            //I want the cell to match the size of the constraint layout too
            view = mInflater.inflate(R.layout.student_cell, parent, false);
        }

        //Find the GUI elements in our custom cell
        tv_j_fname = view.findViewById(R.id.tv_v_cell_fname);
        tv_j_lname = view.findViewById(R.id.tv_v_cell_lname);
        tv_j_username = view.findViewById(R.id.tv_v_cell_username);

        //Get data for this pet from the listOfPets
        //we can access different elements based off the i value that is passed to this function
        Student student = listOfStudents.get(position);


        tv_j_fname.setText(student.getFname());
        tv_j_lname.setText(student.getLname());
        tv_j_username.setText(student.getUsername());


        return view;
    }

}
