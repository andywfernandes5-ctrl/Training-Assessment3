package Module4;

abstract class Shape {
    abstract void display();
}

class Circle extends Shape {
    void display() {
        System.out.println("This is a Circle");
    }
}

public class ShapeDemo {
    public static void main(String[] args) {
        Circle c = new Circle();
        c.display();
    }
}