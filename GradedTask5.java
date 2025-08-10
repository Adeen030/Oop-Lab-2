import java.util.Scanner;
class Time{
    int hours;
    int minutes;
    int seconds;

    public Time() {
        System.out.println("Constructor with no arguments called");

        hours = 5;
        minutes = 30;
        seconds = 50;
    }

    public Time(int hours, int minutes, int seconds) {
        System.out.println("Constructor with arguments called");
        this.hours = hours;
        this.minutes = minutes;
        this.seconds = seconds;
    }

    void displayTime(){
        System.out.println("The time is : " + this.hours + " : " + this.minutes + " : " + this.seconds);
    }

    
}

public class GradedTask5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Time t1 = new Time();
        t1.displayTime();

        System.out.println("Enter Hours : ");
        int h = sc.nextInt();

        System.out.println("Enter Minutes : ");
        int m = sc.nextInt();

        System.out.println("Enter Seconds : ");
        int s = sc.nextInt();

        if(h <= 12 && m <= 60 && s <= 60){
            Time t2 = new Time(h, m, s);
            t2.displayTime();
        }
        else{
            System.out.println("Invalid Time ");
        }
    }    
}
