package service;

import model.Student;

public interface RecordActions {
    void addStudent(Student s);
    void deleteStudent(int roll);
    void updateStudent(Student s);
    Student searchStudent(int roll);
    void viewAllStudents();
}
