public class Rectangle extends Shape{

    private int length;
    private int  breadth;

    Rectangle(){
        this.length = 10;
        this.breadth = 20;
    }

    Rectangle(int l, int b){
        this.length = l;
        this.breadth = b;
    }

    @Override
    void displayDetails() {
        super.displayDetails();

        System.out.println("Rectangle display method called : " +
                "\n length is  : " + length +
                "\n breadth is  : " + breadth);
    }

    @Override
    void draw() {
        System.out.println("Draw method of Rectangle class is called");
    }

    @Override
    void calculateArea() {
        System.out.println("Area of Rectangle is  : " + length * breadth);
    }

    @Override
    void calculatePerimeter() {
        System.out.println("perimeter is : " + 2 * (length + breadth));
    }
}