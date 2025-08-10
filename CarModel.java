import java.util.Scanner;
class Car{

    String modelNumber;

    String partNumber;

    String cost;

    void setParameters(String mod, String part , String cost){
        this.modelNumber = mod;

        this.partNumber = part;

        this.cost = cost;
    }

    void display (){
        System.out.println("Model Number : " + this.modelNumber);

        System.out.println("Part Number : " + this.partNumber);

        System.out.println("Cost : " + this.cost);
    }
}


public class CarModel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Car c1 = new Car();

        System.out.println("What is the Model Number ");
        c1.modelNumber = sc.next();

        System.out.println("What is the Part Number : ");
        c1.partNumber = sc.next();

        System.out.println("What is the cost : ");
        c1.cost = sc.next();

        c1.setParameters(c1.modelNumber, c1.partNumber, c1.cost);

        c1.display();
    }    
}
