public class Circle extends Shape{
    private double radius;

    Circle(){
        this.radius = 10.0;
    }

    Circle(double r){
        this.radius = r;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
    }

    @Override
    void draw() {
        System.out.println("Draw method of Circle class called");
    }

    @Override
    void calculateArea() {
        System.out.println("Area of circle is : " + 3.14 * radius * radius);
    }

    @Override
    void calculatePerimeter() {
        System.out.println("Perimeter of circle is  : " + 2 * 3.14 * radius);
    }
}