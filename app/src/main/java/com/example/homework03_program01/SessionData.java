//=================================================================================================
//Author: Allison DeCarlo
//Date  : 11/09/2025
//Desc  : Student registration system, CRUD application.
//=================================================================================================

package com.example.homework03_program01;

public class SessionData
{
    private static Student selectedStudent;
    public static boolean fillOutStudentData;

    public static Student getSelectedStudent()
    {
        return selectedStudent;
    }

    public static void setSelectedStudent(Student selectedStudent)
    {
        SessionData.selectedStudent = selectedStudent;
    }
}
