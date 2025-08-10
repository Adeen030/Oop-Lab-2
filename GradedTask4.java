import java.util.Scanner;
class Marks{
    int marks1;
    int marks2;
    int marks3;

    public Marks() {
        System.out.println("Constructor with no arguments called");
        marks1 = 90;
        marks2 = 50;
        marks3 = 60;
    }

    public Marks(int marks1, int marks2, int marks3) {
        System.out.println("Constructor with arguments called");
        this.marks1 = marks1;
        this.marks2 = marks2;
        this.marks3 = marks3;
    }

    void displaySum(){
        System.out.println("Sum of marks is : " + (this.marks1 + this.marks2 + this.marks3));
    }

    
}

public class GradedTask4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        Marks s1 = new Marks();

        s1.displaySum();

        System.out.println("Enter marks in subject 1 ");
        int m1 = sc.nextInt();

        System.out.println("Enter marks in subject 2 : ");
        int m2 = sc.nextInt();

        System.out.println("Enter marks in subject 3 : ");
        int m3 = sc.nextInt();

        Marks s2 = new Marks(m1, m2, m3);
        s2.displaySum();
    }
}
