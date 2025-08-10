class Circle{
    double radius;
    String shape;

    public Circle() {
        System.out.println("Constructor with no arguments called ");
        this.radius = 2;
    }

    public Circle(int radius , String shape){
        System.out.println("Constructor with arguments called");
        this.radius = radius;
        this.shape = shape;
    }

    double calcCircumference(){
        return 2 * 3.14 * this.radius;
    }
}


public class GradedTask1 {
    public static void main(String[] args) {
        Circle c1 = new Circle();
        System.out.println("Area of circle is : " + c1.calcCircumference());

        Circle c2 = new Circle(5,"Circle");
        System.out.println("Shape is : " + c2.shape);
        System.out.printf("Circumference is : %.2f\n", c2.calcCircumference());
    }
}
