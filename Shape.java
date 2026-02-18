public abstract class Shape {
    protected String name;

    public Shape(String name){
        this.name = name;
    }

    public abstract double calculateArea();

    public void displayInfo(){
        System.out.println("Shape: "+ name);
        System.out.println("Area: "+ calculateArea());
    }
}
class Circle extends Shape {
    protected double radius;

    public Circle(String name , double radius){
        super(name);
        this.radius = radius;
    }
    public double calculateArea(){
        return Math.PI * radius * radius;
    }
    
}
class Rectangle extends Shape {
     protected double length;
     protected double width;

     public Rectangle(String name , double length , double width){
        super(name);
        this.length = length;
        this.width = width;
     }
     public double calculateArea(){
        return length * width;
     }
    
}
class ShapeTest {
    public static void main(String[] args) {
        Shape circle = new Circle("Circle", 5);
        Shape rectangle = new Rectangle("Rectangle", 4, 6);

        circle.displayInfo();
        System.out.println();
        rectangle.displayInfo();
    }
}

    

