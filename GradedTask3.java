import java.util.Scanner;
class Distance{
    int feet;
    int inches;

    public Distance(){
        System.out.println("Constructor with no arguments called : ");
        this.feet = 30;
        this.inches = 2;
    }

    public Distance(int f , int i){
        System.out.println("Constructor with arguments called : ");
        this.feet = f;
        this.inches = i;
    }

    void display(){
        System.out.println("Distance is " + this.feet + " feet " + "and " + this.inches + " inches");
    }
}


public class GradedTask3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Distance d1 = new Distance();
        d1.display();

        System.out.println("Enter feet : ");
        int f = sc.nextInt();

        System.out.println("Enter inches : ");
        int i = sc.nextInt();

        Distance d2 = new Distance(f, i);
        d2.display();
    }
}
