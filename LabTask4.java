import java.util.Scanner;
class Rectangle{
    int length;
    int width;

    void setDimensions(int l,int w){
        this.length = l;
        this.width = w;
    }

    void displayDimension(){
        System.out.println("Length : " + this.length);
        System.out.println("Width : " + this.width);
    }
    void area(){
        System.out.println("Area of Rectangle is : " + this.width * this.length);
    }

    void perimeter(){
        System.out.println("Perimeter of Rectangle is : " + 2*(this.length + this.width));
    }
}

public class LabTask4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Rectangle r1 = new Rectangle();
        System.out.println("Enter length of rectangle : ");
        r1.length = sc.nextInt();

        System.out.println("Enter width of rectangle : ");
        r1.width = sc.nextInt();

        r1.setDimensions(r1.length, r1.width);
        r1.displayDimension();
        r1.area();
        r1.perimeter();
    }
}
