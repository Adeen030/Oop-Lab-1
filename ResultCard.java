class Student{
    String studentName;
    String courseName;
    String grade;

    void display(){
        System.out.println("Student Name : " + this.studentName);

        System.out.println("Course Name : " + this.courseName);

        System.out.println("Grade : " + this.grade);
    }
}


public class ResultCard{
    public static void main(String[] args) {
        Student s1 = new Student();

        s1.studentName = "Adeen";

        s1.courseName = "Programming";

        s1.grade = "A";

        Student s2 = new Student();

        s2.studentName = "Anas";

        s2.courseName = "ICT";

        s2.grade = "A";

        s1.display();

        s2.display();
    }
}