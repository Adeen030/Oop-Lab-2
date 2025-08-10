import java.util.Scanner;
class Rectangle{
    int length; 
    int width;

    int calcArea(){
        return (this.length * this.width);
    }
}





public class SolvedTask1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Rectangle r1 = new Rectangle();

        System.out.println("Enter length of rectangle : ");
        r1.length = sc.nextInt();

        System.out.println("Enter width of rectangle : ");
        r1.width = sc.nextInt();

        System.out.println("Area of rectangle is : " + r1.calcArea());
    }


}