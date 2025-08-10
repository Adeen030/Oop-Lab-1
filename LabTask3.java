import java.util.Scanner;
class Car{
    String company;
    int capacity;
    int speed;
    String engine;
    double mileage;

    Car(){

    }
    Car(String company,int capacity,int speed,String engine,double mileage){
        this.company = company;
        this.capacity = capacity;
        this.speed = speed;
        this.engine = engine;
        this.mileage = mileage;
    }

    void display(){
        System.out.println("Company Name : " + company);

        System.out.println("Capacity : " + capacity);

        System.out.println("Speed : " + speed + " " + "km/hr");

        System.out.println("Engine : " + engine);

        System.out.println("Mileage : " + mileage);
    }
}




public class LabTask3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Car c1 = new Car();
        System.out.println("Company Of Car : ");
        c1.company = sc.next();

        System.out.println("Passenger Capacity : ");
        c1.capacity = sc.nextInt();

        System.out.println("Speed of Car : ");
        c1.speed = sc.nextInt();

        System.out.println("Type Of Engine : ");
        c1.engine = sc.next();

        System.out.println("Mileage Of Car : ");
        c1.mileage = sc.nextDouble();

        Car c2 = new Car(c1.company,c1.capacity,c1.speed,c1.engine,c1.mileage);
        c2.display();
    }
}
