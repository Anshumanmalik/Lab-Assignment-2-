package service;

import java.util.*;
import model.Student;

public class StudentManager implements RecordActions {
    private Map<Integer,Student> map = new HashMap<>();

    @Override
    public void addStudent(Student s){
        if(map.containsKey(s.getRollNo())){
            System.out.println("Duplicate Roll Number Not Allowed.");
            return;
        }
        map.put(s.getRollNo(), s);
        System.out.println("Student Added Successfully.
");
    }

    @Override
    public void deleteStudent(int roll){
        if(map.remove(roll) != null)
            System.out.println("Student Deleted Successfully.
");
        else
            System.out.println("Record Not Found.
");
    }

    @Override
    public void updateStudent(Student s){
        if(map.containsKey(s.getRollNo())){
            map.put(s.getRollNo(), s);
            System.out.println("Student Updated Successfully.
");
        }
        else{
            System.out.println("Record Not Found. Cannot Update.
");
        }
    }

    @Override
    public Student searchStudent(int roll){
        return map.get(roll);
    }

    @Override
    public void viewAllStudents(){
        if(map.isEmpty()){
            System.out.println("No Students Available.
");
            return;
        }
        for(Student s : map.values())
            s.displayInfo();
    }
}
