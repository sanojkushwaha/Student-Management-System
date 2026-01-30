package com.sms.model;

import java.util.Scanner;

public class Main {
    //Purpose: menu+user i/p
    //concepts: Scanner, loop, switch and exception handling
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 1 to 6 for choose service you want get::");

        StudentService service=new StudentService();
        while(true)
        {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            try{
                int choice=sc.nextInt();
                 switch(choice){
                     case 1:
                         //you enter in add student section
                         System.out.print("Enter ID: ");
                         int id = sc.nextInt();
                         sc.nextLine();

                         System.out.print("Enter Name: ");
                         String name = sc.nextLine();

                         System.out.print("Enter Age: ");
                         int age = sc.nextInt();
                         sc.nextLine();

                         System.out.print("Enter Course: ");
                         String course = sc.nextLine();
                         //create student constructor
                         Stusents li=new Stusents(name, id, age, course);
                         service.addstudent(li);
                         break;

                     case 2:
                         //you enter in view section
                         service.viewstudent();
                         break;

                     case 3:
                         //enters in searchbyid
                         System.out.println("Enter Id to search :");
                         int searchId=sc.nextInt();

                         Stusents found=service.searchStudentBy_id(searchId);

                         if(found != null)
                         {
                             System.out.println(found);
                         }else{
                             System.out.println("Student not found!!");
                         }
                         break;

                     case 4:
                         System.out.println("Enter id to update: ");
                         int updateId=sc.nextInt();
                         sc.nextLine();

                         System.out.print("Enter new Name: ");
                         String newName = sc.nextLine();

                         System.out.print("Enter new Age: ");
                         int newAge = sc.nextInt();
                         sc.nextLine();

                         System.out.print("Enter new Course: ");
                         String newCourse = sc.nextLine();


                         boolean updated =service.updateStudent(updateId, newName, newAge, newCourse);

                         if(updated){
                             System.out.println("Student updated ");
                         }else{
                             System.out.println("Student not found !!!");
                         }
                         break;

                     case 5:
                         //enters in delete section
                         System.out.println("Enter Id to delete :");
                         int deleteId=sc.nextInt();

                         boolean deleted=service.deletestudent(deleteId);

                         if(deleted)
                         {
                             System.out.println("student deleted ");
                         }else{
                             System.out.println("Student not deleted....");
                         }
                         break;

                     case 6:
                         //enter 6 to program end
                         System.out.println("Thank you. program ended!!");
                         sc.close();

                         break;


                     default:
                         System.out.println("Invalid choice ");
                 }
            }
             catch (Exception e)
             {
                 System.out.println("you Enter invalid input please try again....");
                 sc.nextLine(); //clear buffer
             }
        }

    }
}
