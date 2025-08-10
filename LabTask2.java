import java.util.Scanner;
class TimeClass{
    int hour;

    int minute;

    int seconds;

    boolean isAm;

    String meridian;


    void setTime(int hour, int minute, int seconds, boolean isAm){
        this.hour = hour;
        this.minute = minute;
        this.seconds = seconds;
        if(isAm == false){
            this.isAm = false;
        }
        else{
            this.isAm = true;
        }
    }

    void displayTime(){
        System.out.println(hour + " : " + minute + " : " + seconds + " " + meridian);
    }
}


public class LabTask2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TimeClass t1 = new TimeClass();

        System.out.println("Enter The Hours (1 - 12)");
        t1.hour = sc.nextInt();

        System.out.println("Enter Minutes : (1 - 60)");
        t1.minute = sc.nextInt();

        System.out.println("Enter Seconds : (1 - 60)");
        t1.seconds = sc.nextInt();

        System.out.println("Is It Morning ? Yes / No");
        String ans = sc.next();
        if(ans.equals("Yes")){
            t1.isAm = true;
            t1.meridian = "am";
        }
        else{
            t1.isAm = false;
            t1.meridian = "pm";
        }

        t1.setTime(t1.hour, t1.minute, t1.seconds, t1.isAm);
        t1.displayTime();
    }
}
