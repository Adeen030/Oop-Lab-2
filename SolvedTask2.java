class Rectangle{
    int length;
    int width;

    public Rectangle() {
        length = 5;
        width = 2;
    }

    public Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }

    int calcArea(){
        return(this.length * this.width);
    }

    
}

public class SolvedTask2 {
    public static void main(String[] args) {

        Rectangle r1 = new Rectangle();

        System.out.println("The are of rectangle is : " + r1.calcArea());

        Rectangle r2 = new Rectangle(10, 20);
        
        System.out.println("Area of rectangle is : " + r2.calcArea());
    }
}
