package com.Project;

import java.util.ArrayList;
class StudentManagement{

    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student){
        students.add(student);
    }

    public ArrayList<Student> getAllStudents(){
        return students;
    }

    public Student getStudentById(int id){
        for(int i = 0; i<students.size();i++){
            Student s = students.get(i);
            if(s.getId() == id){
                return s;
            }
        }
        return null;
    }

    public void updateStudent(int id, Student updatedStudent) {
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            if (s.getId() == id) {
                students.set(i, updatedStudent);
                System.out.println("Student updated successfully!");
                return;
            }
        }
        System.out.println("Student with ID " + id + " not found!");
    }


    public void deleteStudent(int id){
        for(int i = 0; i<students.size();i++){
            Student s = students.get(i);
            if(s.getId() == id){
                students.remove(i);
                break;
            }
        }
    }

    public ArrayList<Student>sortByMarks(){
        for(int i = 0; i < students.size() - 1; i++){
            for(int j = 0; j < students.size() - i - 1; j++){
                if(students.get(j).getMarks() > students.get(j + 1).getMarks()){
                    Student temp = students.get(j);
                    students.set(j, students.get(j + 1));
                    students.set(j + 1, temp);
                }
            }
        }
        return students;
    }

}