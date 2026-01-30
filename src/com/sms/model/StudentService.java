package com.sms.model;

import java.util.ArrayList;

public class StudentService {
    private ArrayList<Stusents> list=new ArrayList<>();
    //add student
    public void addstudent(Stusents std){

        list.add(std);
        System.out.println("Student adding successfully.");
    }
    // views all student
    public void viewstudent(){
        if(list.isEmpty()){
            System.out.println("No Student found!");
            return;
        }
        for(Stusents s: list)
        {//print all students details
            System.out.println(s);
        }
    }

    // Search student by id
    public Stusents searchStudentBy_id(int id){
        for(Stusents s:list)
        {
            if(s.getId()==id)
            {
                return s;
            }
        }
        return null;
    }

    //Update student
    public boolean updateStudent(int id , String name, int age ,String course )
    {
        Stusents list=searchStudentBy_id(id);

        if(list != null)
        {
           // list.setId(id);
            list.setName(name);
            list.setAge(age);
            list.setCourse(course);
            return true;
        }
        return false;
    }

    //delete student
    public boolean deletestudent(int id)
    {
        Stusents li=searchStudentBy_id(id);

        if(list != null){
            list.remove(id);
            return true;
        }
        return false;
    }
}
