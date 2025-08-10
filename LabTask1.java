import java.util.*;
class Students{
    Scanner sc = new Scanner(System.in);
    String name;

    String rollNumber;

    String courseName;

    String semesterNumber;

    String attendance;

    int regCourses;

    double cgpa;

    void attendance(){
        System.out.println("Is the Student Present Today ? ");
        String ans = sc.next();
        if(ans.equals("Present")){
            this.attendance = "Present";
        }
        else{
            this.attendance = "Absent";
        }
    }

    void display(){
        System.out.println("Student Name : " + this.name);

        System.out.println("Course Name : " + this.courseName);

        System.out.println("Roll Number : " + this.rollNumber);

        System.out.println("Semester : " + this.semesterNumber);

        System.out.println("Attendance : " + this.attendance);

        System.out.println("Number of registered courses : " + this.regCourses);

        System.out.println("Cgpa Of Student : " + this.cgpa);
    }
}


public class LabTask1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Students s1 = new Students();

        System.out.println("Enter name of student : ");
        s1.name = sc.nextLine();

        System.out.println("Enter Roll Number : ");
        s1.rollNumber = sc.next();

        System.out.println("Enter Semester Number : ");
        s1.semesterNumber = sc.next();

        System.out.println("Enter Degree Name : ");
        s1.courseName = sc.nextLine();
        sc.nextLine();

        s1.attendance();

        System.out.println("Enter the Number of registered Courses : ");
        s1.regCourses = sc.nextInt();

        System.out.println("Enter Cgpa Of Student : ");
        s1.cgpa = sc.nextDouble();

        s1.display();
    }    
}
