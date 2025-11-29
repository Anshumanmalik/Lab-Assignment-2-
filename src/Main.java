import java.util.Scanner;
import model.Student;
import service.StudentManager;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        StudentManager sm = new StudentManager();

        while(true){
            System.out.println("===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Delete Student");
            System.out.println("3. Update Student");
            System.out.println("4. Search Student");
            System.out.println("5. View All Students");
            System.out.println("6. Demo Overloading & Overriding");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            String ch = sc.nextLine();

            switch(ch){
                case "1":
                    System.out.print("Enter Roll No: ");
                    int r = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter Name: ");
                    String n = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String e = sc.nextLine();
                    System.out.print("Enter Course: ");
                    String c = sc.nextLine();
                    System.out.print("Enter Marks: ");
                    double m = Double.parseDouble(sc.nextLine());

                    sm.addStudent(new Student(r,n,e,c,m));
                    break;

                case "2":
                    System.out.print("Enter Roll No to Delete: ");
                    sm.deleteStudent(Integer.parseInt(sc.nextLine()));
                    break;

                case "3":
                    System.out.print("Enter Roll No: ");
                    int ur = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter New Name: ");
                    String un = sc.nextLine();
                    System.out.print("Enter New Email: ");
                    String ue = sc.nextLine();
                    System.out.print("Enter New Course: ");
                    String uc = sc.nextLine();
                    System.out.print("Enter New Marks: ");
                    double um = Double.parseDouble(sc.nextLine());

                    sm.updateStudent(new Student(ur,un,ue,uc,um));
                    break;

                case "4":
                    System.out.print("Enter Roll No: ");
                    Student s = sm.searchStudent(Integer.parseInt(sc.nextLine()));
                    if(s != null) s.displayInfo();
                    else System.out.println("Record Not Found.
");
                    break;

                case "5":
                    sm.viewAllStudents();
                    break;

                case "6":
                    Student sd=new Student(200,"Test","test@mail.com","CSE",80);
                    sd.displayInfo("This is overloaded display().");
                    break;

                case "7":
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid Option.
");
            }
        }
    }
}
