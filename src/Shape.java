public abstract class Shape {
    private int side;

    Shape(){
        this.side = 10;
    }

    Shape(int side){
        this.side = side;
    }

    //non-abstract method
    void displayDetails(){
        System.out.println("Side is  : " + side);
    }

    //abstract methods
    abstract void draw();
    abstract void calculateArea();
    abstract void calculatePerimeter();
}