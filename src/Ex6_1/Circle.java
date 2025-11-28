package Ex6_1;

public abstract class Circle extends Shape {
    public double radius =1.0;
    public Circle(){}
    public Circle(double radius){
        this.radius=radius;
    }
    public Circle(double radius,String color,boolean filled){
        super(color, filled);
        this.radius=radius;
    }
    public double getRadius(){
        return radius;
    }
    


}

