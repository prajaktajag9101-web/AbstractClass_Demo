public class Triangle extends Shape{

    public double base;
    public double height;
    public double sideOfTriangle;

    Triangle(){
        this.base = 6.0;
        this.height = 4.0;
        this.sideOfTriangle = 5.0;
    }

    Triangle(double b, double h, double side){
        this.base = b;
        this.height = h;
        this.sideOfTriangle = side;
    }

    @Override
    void draw() {
        System.out.println("Draw method of Triangle class is called");
    }

    @Override
    void calculateArea() {
        System.out.println("Area of triangle is  : " + (0.5 * (base * height)));
    }

    @Override
    void calculatePerimeter() {
        System.out.println("Perimeter is  : " + (3.0 * sideOfTriangle) );
    }
}