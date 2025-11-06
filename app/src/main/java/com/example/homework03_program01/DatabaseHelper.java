//=================================================================================================
//Author: Allison DeCarlo
//Date  : 11/09/2025
//Desc  : Student registration system, CRUD application.
//=================================================================================================

package com.example.homework03_program01;

import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper
{
    private static final String database_name = "StudentInfo.db";
    private static final String students_table_name = "Students";
    private static final String majors_table_name = "Majors";

    public DatabaseHelper(Context c)
    {
        //we will use this to create the database
        //it accepts: the context, the name of the database, factory (leave null), and version number
        //If your database becomes corrupt or the information in the database is wrong
        //change the version number
        //super is used to call the functionality of the base class SQLiteOpenHelper and
        //then executes the extended (DatabaseHelper)
        super(c, database_name, null, 2);
    }

    @Override
    public void onCreate(SQLiteDatabase db)
    {
        //this is where we will create the tables in our database
        //Create table in the database
        //execute the sql statement on the database that was passed to the function called db
        db.execSQL("CREATE TABLE " + majors_table_name + " (majorId integer primary key autoincrement not null, majorPrefix varchar(50), major varchar(50) unique);");
        db.execSQL("CREATE TABLE " + students_table_name + " (username varchar(50) primary key not null, fname varchar(50), lname varchar(50), email varchar(50), age integer, gpa real, majorId integer, foreign key (majorId) references " + majors_table_name + " (majorId));");

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion)
    {
        //delete the tables in the db if they exist
        db.execSQL("DROP TABLE IF EXISTS " + students_table_name + ";");
        db.execSQL("DROP TABLE IF EXISTS " + majors_table_name + ";");

        //recreate the tables
        onCreate(db);
    }

    public String getStudentsTableName()
    {
        return students_table_name;
    }

    public String getMajorsTableName()
    {
        return majors_table_name;
    }

    //this function will only be used once to add dummy data to my students table
    private void initStudents()
    {
        //this will do its own error checking
        //we only want to add the data if nothing is currently in the table
        //this wil ensure we do not add the data more than once.
        if(countRecordsFromTable(students_table_name) == 0)
        {
            //get a writeable version of the database
            //we need a writeable version because we are going to write to the database
            SQLiteDatabase db = this.getWritableDatabase();

            //insert dummy data into the user table if there is nothing in the table
            //we do not want to do this more than once so it needs to be surrounded with the if
            //statement above.
            db.execSQL("INSERT INTO " + students_table_name + " (username, fname, lname, email, age, gpa, majorId) VALUES ('1231233yuh', 'Allyhoop', 'Gangsta', 'baller123@yahoo.com', 19, 2.1, 1);");
            db.execSQL("INSERT INTO " + students_table_name + " (username, fname, lname, email, age, gpa, majorId) VALUES ('userNAMEEEE', 'Master', 'Chief', 'UNSC117@gmail.com', 21, 4.0, 4);");
            db.execSQL("INSERT INTO " + students_table_name + " (username, fname, lname, email, age, gpa, majorId) VALUES ('thisIsAUsername', 'Doug', 'Dude', 'ddude@richcompany.gov', 25, 3.2, 3);");
            db.execSQL("INSERT INTO " + students_table_name + " (username, fname, lname, email, age, gpa, majorId) VALUES ('probUsername', 'Craig', 'List', 'craig.list@icloud.com', 16, 1.2, 5);");
            db.execSQL("INSERT INTO " + students_table_name + " (username, fname, lname, email, age, gpa, majorId) VALUES ('psmith', 'Paul', 'Smith', 'psmith@school.edu', 22, 3.8, 7);");
            db.execSQL("INSERT INTO " + students_table_name + " (username, fname, lname, email, age, gpa, majorId) VALUES ('usahname', 'Steve', 'Mojang', 'minecraft@yahoo.com', 13, 3.9, 2);");
            db.execSQL("INSERT INTO " + students_table_name + " (username, fname, lname, email, age, gpa, majorId) VALUES ('pinkslime', 'Beatrix', 'LeBeau', 'slimerancher@gmail.com', 20, 3.5, 6);");

            //close the database
            db.close();

        }
    }

    public void initAllTables()
    {
        initMajors();
        initStudents();

    }

    private void initMajors()
    {
        //this will do its own error checking
        //we only want to add the data if nothing is currently in the table
        //this wil ensure we do not add the data more than once.
        if(countRecordsFromTable(majors_table_name) == 0)
        {
            //gey a writeable version of database
            //we need a writable version because we are going to write to the database
            SQLiteDatabase db = this.getWritableDatabase();

            db.execSQL("INSERT INTO " + majors_table_name + " (major, majorPrefix) VALUES ('Business', 'BUS');");
            db.execSQL("INSERT INTO " + majors_table_name + " (major, majorPrefix) VALUES ('Computer Science', 'CIS');");
            db.execSQL("INSERT INTO " + majors_table_name + " (major, majorPrefix) VALUES ('Physics', 'PHY');");
            db.execSQL("INSERT INTO " + majors_table_name + " (major, majorPrefix) VALUES ('Law', 'LAW');");
            db.execSQL("INSERT INTO " + majors_table_name + " (major, majorPrefix) VALUES ('Welding', 'WELD');");
            db.execSQL("INSERT INTO " + majors_table_name + " (major, majorPrefix) VALUES ('Farming', 'FARM');");
            db.execSQL("INSERT INTO " + majors_table_name + " (major, majorPrefix) VALUES ('Math', 'MATH');");

            db.close();
        }
    }

    public int countRecordsFromTable(String tableName)
    {
        //get an instance of the a readable database
        //we only need readable because we are not adding anything to the database with this action
        SQLiteDatabase db = this.getReadableDatabase();

        //count the number of entries in the table that was passed to the function
        //this is a built-in function
        int numRows = (int) DatabaseUtils.queryNumEntries(db, tableName);

        //whenever you open the database you need to close it
        db.close();

        return numRows;
    }

    public String getMajorNameGivenMajorId(int majorId)
    {
        String major = "";
        String selectStatement = "SELECT major FROM " + majors_table_name + " WHERE majorId = " + majorId + ";";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectStatement, null);

        if (cursor != null && cursor.moveToFirst())
        {
            major = cursor.getString(0);
            cursor.close();
        }

        db.close();
        return major;
    }


    public String getMajorPrefixGivenMajorId(int majorId)
    {
        String prefix = "";
        String selectStatement = "SELECT majorPrefix FROM " + majors_table_name + " WHERE majorId = " + majorId + ";";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectStatement, null);

        if (cursor != null && cursor.moveToFirst())
        {
            prefix = cursor.getString(0);
            cursor.close();
        }

        db.close();
        return prefix;

    }

    public int getMajorIdGivenMajorPrefix(String majorPrefix)
    {
        int majorId = -999;
        String selectStatement = "SELECT majorId FROM " + majors_table_name + " WHERE majorPrefix ='" + majorPrefix + "';";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectStatement, null);

        if (cursor != null && cursor.moveToFirst())
        {
            majorId = cursor.getInt(0);
            cursor.close();
        }

        db.close();
        return majorId;
    }


    public void getAllStudentDataGivenUsername(String username)
    {
        //if the userId was found in the table then this userId has user data associated with it
        if (usernameExists(username))
        {
            //I will retrieve all of this information form the user table
            Student selectedStudent = new Student();

            //query to get the user data
            String selectAll = "SElECT * FROM " + students_table_name + " WHERE username = '" + username + "';";

            //get a readable version of the database
            SQLiteDatabase db = this.getReadableDatabase();

            //run the query
            Cursor cursor = db.rawQuery(selectAll, null);

            //see if there way anything returned
            if (cursor != null)
            {
                //move the cursor to the first record
                cursor.moveToFirst();

                //parse the record into individual columns
                selectedStudent.setUsername(cursor.getString(0));
                selectedStudent.setFname(cursor.getString(1));
                selectedStudent.setLname(cursor.getString(2));
                selectedStudent.setEmail(cursor.getString(3));
                selectedStudent.setAge(cursor.getInt(4));
                selectedStudent.setGpa(cursor.getFloat(5));
                selectedStudent.setMajorId(cursor.getInt(6));


                db.close();
                SessionData.setSelectedStudent(selectedStudent);
            }
            else
            {
                db.close();
                SessionData.setSelectedStudent(null);
            }

            cursor.close();
        }
    }

    public boolean majorExists(String major)
    {
        //get rid of white space, get rid of caps
        major = major.replaceAll("\\s+", "").toLowerCase();
        SQLiteDatabase db = this.getReadableDatabase();

        String selectStatement = "SELECT major FROM " + majors_table_name + ";";
        Cursor cursor = db.rawQuery(selectStatement, null);

        boolean exists = false;

        if (cursor.moveToFirst())
        {
            do
            {
                String dbMajor = cursor.getString(0).replaceAll("\\s+", "").toLowerCase();
                if (major.equals(dbMajor))
                {
                    exists = true;
                    break;
                }
            }
            while (cursor.moveToNext());
            cursor.close();
        }

        db.close();
        return exists;
    }
    public boolean majorPrefixExists(String majorPrefix)
    {
        //get rid of white space, get rid of caps
        majorPrefix = majorPrefix.replaceAll("\\s+", "").toLowerCase();
        SQLiteDatabase db = this.getReadableDatabase();

        String selectStatement = "SELECT majorPrefix FROM " + majors_table_name + ";";
        Cursor cursor = db.rawQuery(selectStatement, null);

        boolean exists = false;

        if (cursor.moveToFirst())
        {
            do
            {
                String dbMajorPrefix = cursor.getString(0).replaceAll("\\s+", "").toLowerCase();
                if (majorPrefix.equals(dbMajorPrefix))
                {
                    exists = true;
                    break;
                }
            }
            while (cursor.moveToNext());
            cursor.close();
        }

        db.close();
        return exists;
    }

    //This function is only for testing
    public void deleteMajorFromDB(String majorPrefix)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        String deleteStatement = "DELETE FROM " + majors_table_name + " WHERE majorPrefix = '" + majorPrefix + "';";
        db.execSQL(deleteStatement);
        db.close();
    }


    public boolean usernameExists(String username)
    {
        SQLiteDatabase db = this.getReadableDatabase();

        String checkUsername = "SELECT count(username) FROM " + students_table_name + " WHERE username = '" + username + "';";

        //run the query
        //cursor could return more than one value depending on the query
        //In this case, cursor only returns one value
        Cursor cursor = db.rawQuery(checkUsername, null);

        //move the cursor to the first return value
        cursor.moveToFirst();
        //we are only expecting one thing returned to us, so the index should be 0
        int count = cursor.getInt(0);

        cursor.close();
        db.close();

        //if the count is not 0, the username was found in the database
        if (count != 0)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    public ArrayList<String> getAllMajors()
    {
        String selectStatement = "SELECT majorPrefix FROM " + majors_table_name + ";";
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(selectStatement, null);
        ArrayList<String> majors = new ArrayList<>();

        if (cursor.moveToFirst())
        {
            do
            {
                //we are only asking for one thing
                String prefix = cursor.getString(0);

                majors.add(prefix);
            }
            while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return majors;
    }

    public ArrayList<String> getAllMajorsForSearch()
    {
        String selectStatement = "SELECT majorPrefix FROM " + majors_table_name + ";";
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(selectStatement, null);
        ArrayList<String> majors = new ArrayList<>();

        //empty spot so the user can have no set major for filtering
        majors.add("");

        if (cursor.moveToFirst())
        {
            do
            {
                //we are only asking for one thing
                String prefix = cursor.getString(0);

                majors.add(prefix);
            }
            while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return majors;
    }


    public ArrayList<Student> getAllStudents()
    {
        String selectStatement = "SELECT fname, lname, username FROM " + students_table_name + ";";
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(selectStatement, null);
        ArrayList<Student> students = new ArrayList<>();

        //does do first then goes to while
        if (cursor.moveToFirst())
        {
            //we need a loop for this because we do not know how many students there is
            do
            {
                //returned to us by the query
                String fname = cursor.getString(0);
                String lname = cursor.getString(1);
                String username = cursor.getString(2);

                Student student = new Student();
                student.setFname(fname);
                student.setLname(lname);
                student.setUsername(username);

                students.add(student);
            }
            while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return students;

    }

    public ArrayList<Student> getAllStudentsSearch()
    {
        String selectStatement = "SELECT fname, lname, username, email, age, gpa, majorId FROM " + students_table_name + ";";
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(selectStatement, null);
        ArrayList<Student> students = new ArrayList<>();

        //does do first then goes to while
        if (cursor.moveToFirst())
        {
            //we need a loop for this because we do not know how many students there is
            do
            {
                //returned to us by the query
                String fname = cursor.getString(0);
                String lname = cursor.getString(1);
                String username = cursor.getString(2);
                String email = cursor.getString(3);
                int age = cursor.getInt(4);
                float gpa = cursor.getFloat(5);
                int majorId = cursor.getInt(6);

                Student student = new Student();
                student.setFname(fname);
                student.setLname(lname);
                student.setUsername(username);
                student.setEmail(email);
                student.setAge(age);
                student.setGpa(gpa);
                student.setMajorId(majorId);

                students.add(student);
            }
            while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return students;
    }

    public void addMajorToDB(Major m)
    {
        SQLiteDatabase db = this.getWritableDatabase();

        String insertMajor = "INSERT INTO " + majors_table_name + " (major, majorPrefix) VALUES ('" + m.getMajorName() + "','" + m.getMajorPrefix() + "');";
        db.execSQL(insertMajor);

        db.close();
    }

    public void updateStudentInDB(Student s)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        String updateStatement = "UPDATE " + students_table_name + " SET fname = '" + s.getFname() + "', lname = '" + s.getLname() + "', email = '" + s.getEmail() + "', age = '" + s.getAge() + "', gpa = '" + s.getGpa() + "', majorId = '" + s.getMajorId() + "' WHERE username = '" + s.getUsername() +"';";
        db.execSQL(updateStatement);

        db.close();
    }


    public void addStudentToDB(Student s)
    {
        //get an instance of a writeable database
        SQLiteDatabase db = this.getWritableDatabase();

        String insertStudent = "INSERT INTO " + students_table_name + " (username, fname, lname, email, age, gpa, majorId) VALUES ('" + s.getUsername() + "','" + s.getFname() + "','" + s.getLname() + "','" + s.getEmail() + "'," + s.getAge() + "," + s.getGpa() + ",'" + s.getMajorId() + "');";
        db.execSQL(insertStudent);

        db.close();
    }

    public void deleteStudentFromDB(String username)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        String deleteStatement = "DELETE FROM " + students_table_name + " WHERE username = '" + username + "';";
        db.execSQL(deleteStatement);
        db.close();
    }

    public ArrayList<Student> searchForStudent(String fname, String lname, String email, String username, String operator, int age, int majorId, float minGpa, float maxGpa)
    {
        ArrayList<Student> listStudents = new ArrayList<>();

        String fnameCol = students_table_name + ".fname";
        String lnameCol = students_table_name + ".lname";
        String emailCol = students_table_name + ".email";

        //Unicode is used here. u2265 is >= and u2264 is <=
        if (!operator.isEmpty())
        {
            String operatorCorrected = "";
            if (operator.equals("\u2265"))
            {
                operatorCorrected = ">=";
                operator = operatorCorrected;
            }
            else if (operator.equals("\u2264"))
            {
                operatorCorrected = "<=";
                operator = operatorCorrected;
            }
        }

        String ageCol = students_table_name + ".age";
        String majorIdCol = students_table_name + ".majorId";
        String gpaCol = students_table_name + ".gpa";
        String usernameCol = students_table_name + ".username";

        String selectStatement = "SELECT " + fnameCol + "," + lnameCol + "," + emailCol + "," + ageCol + "," + majorIdCol + "," + gpaCol + "," + usernameCol + " FROM " + students_table_name +  " WHERE ";

        if (fname.isEmpty())
        {
            selectStatement += "fname is not null and ";
        }
        else
        {
            selectStatement += "fname = '" + fname + "' and ";
        }

        if (lname.isEmpty())
        {
            selectStatement += "lname is not null and ";

        }
        else
        {
            selectStatement += "lname = '" + lname + "' and ";
        }

        if (email.isEmpty())
        {
            selectStatement += "email is not null and ";
        }
        else
        {
            selectStatement += "email = '" + email + "' and ";
        }

        if (age > 0)
        {
            selectStatement += "age = " + age + " and ";
        }
        else
        {
            selectStatement += "age is not null and ";
        }

        if (majorId > 0)
        {
            selectStatement += "majorId = " + majorId + " and ";
        }
        else
        {
            selectStatement += "majorId is not null and ";
        }

        if (minGpa >= 0 && maxGpa >= 0)
        {
            if (operator.equals(">"))
            {
                selectStatement += "gpa > " + minGpa + " and gpa < " + maxGpa  + " and ";
            }
            else if (operator.equals("<"))
            {
                selectStatement += "gpa < " + maxGpa + " AND gpa > " + minGpa + " and ";
            }
            else if (operator.equals(">="))
            {
                selectStatement += "gpa >= " + minGpa + " AND gpa <= " + maxGpa  + " and ";
            }
            else if (operator.equals("<="))
            {
                selectStatement += "gpa <= " + maxGpa + " AND gpa >= " + minGpa + " and ";
            }
        }
        else
        {
            selectStatement += "gpa is not null and ";
        }


        if (username.isEmpty())
        {
            selectStatement += "username is not null;";
        }
        else
        {
            selectStatement += "username = '" + username + "';";
        }

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectStatement, null);

        if (cursor.moveToFirst())
        {
            do
            {
                //"SELECT " + fnameCol + "," + lnameCol + "," + emailCol + "," + ageCol + "," + majorIdCol + "," + gpaCol + "," + usernameCol + " FROM " + students_table_name +  " WHERE ";
                //we will receive 4 columns from the query
                String firstname = cursor.getString(0);
                String lastname = cursor.getString(1);
                String emailFinal = cursor.getString(2);
                int ageFinal = cursor.getInt(3);
                int majorIdFinal = cursor.getInt(4);
                float gpaFinal = cursor.getFloat(5);
                String usernameFinal = cursor.getString(6);


                Student s = new Student();
                s.setFname(firstname);
                s.setLname(lastname);
                s.setUsername(usernameFinal);
                s.setEmail(emailFinal);
                s.setAge(ageFinal);
                s.setMajorId(majorIdFinal);
                s.setGpa(gpaFinal);

                listStudents.add(s);
            }
            while(cursor.moveToNext());
        }

        for (int i = 0; i < listStudents.size(); i++)
        {
            Log.d("STUDENTS WITH CRITERIA: " , listStudents.get(i).getFname());
        }

        return listStudents;

    }


}
