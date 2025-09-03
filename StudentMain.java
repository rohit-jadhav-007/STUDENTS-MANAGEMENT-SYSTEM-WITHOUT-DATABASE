package com.Project;

import java.util.Scanner;
class StudentMain{

    public static void main(String args[]){
        
        StudentManagement sm = new StudentManagement();
        Scanner sc = new Scanner(System.in);
        
        int choice;
        do {
            System.out.println("<-------STUDENT MANAGEMENT SYSTEM");
            System.out.println("1. Add Student ");
            System.out.println("2. View All Student");
            System.out.println("3. Get Student by ID ");
            System.out.println("4. Update Student ");
            System.out.println("5. Delete Student ");
            System.out.println("6. Sort Student by ID");
            System.out.println("0. Exit");
            System.out.println("Enter choice : ");
            choice = sc.nextInt();


            switch(choice){
                case 1:
                    System.out.print("Enter ID : ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Student Name : ");
                    String name = sc.nextLine();
                    System.out.print("Enter age : "); 
                    int age = sc.nextInt();
                    System.out.print("Enter marks : ");
                    int marks = sc.nextInt();
                    sm.addStudent(new Student(id, name, age, marks));
                    break;

                case 2:
                    sm.getAllStudents();
                break;

                case 3:
                    System.out.print("Enter ID :");
                    int searchId = sc.nextInt();
                    System.out.print(sm.getStudentById(searchId));
                    break;

                case 4:
                    System.out.print("Enter ID to update : ");
                    int updateId = sc.nextInt();
                    sm.getStudentById(updateId);
                    Student existingStudent = sm.getStudentById(updateId);

                    if (existingStudent == null) {
                        System.out.println("Student with ID " + updateId + " not found!");
                    } else {
                        System.out.print("Enter Name: ");
                        String newName = sc.nextLine();
                        System.out.print("Enter Age: ");
                        int newAge = sc.nextInt();
                        System.out.print("Enter Marks: ");
                        int newMarks = sc.nextInt();
                        sm.updateStudent(updateId, new Student(updateId, newName, newAge, newMarks));
                    }
                    break;

                case 5:
                    System.out.print("Enter id to be delete : ");
                    int deletedID = sc.nextInt();
                    sm.deleteStudent(deletedID);
                    break;

                case 6:
                    System.out.print("Sorted By Marks : " + sm.sortByMarks());
                    break;

                case 0:
                    System.out.println("EXITING");
                
                default:
                System.out.println("Invalid choice");

            }
        }while(choice!=0);
        sc.close();
    }
}