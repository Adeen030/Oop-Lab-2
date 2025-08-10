class Point{
    int x;
    int y;

    public Point() {
        x = 1;
        y = 2;
    }

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    void setX(int a){
        x = a;
    }

    void setY(int b){
        y = b;
    }

    void display(){
        System.out.println("X coordinate is : " + x + " " + "and Y coordinate is : " + y);
    }
    void movePoint(int a, int b){
        x = x + a;
        y = y + b;

        System.out.println("X coordinate after moving is : " + x + " and Y coordinate after moving is : " + y);
    }
    
}


public class SolvedTask3 {
    public static void main(String[] args) {
        Point p1 = new Point();
        p1.movePoint(2, 3);
        p1.display();

        Point p2 = new Point(2, 3);
        p2.movePoint(2, 3);
        p2.display();
    }
}
