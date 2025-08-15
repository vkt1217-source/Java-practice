import java.util.Scanner;
public class Abstraction{
    public static void main(String[]args){
        Circle cir = new Circle();
        cir.getdisplay();
        cir.calculateArea();
        cir.circumference();
    }
}

abstract class Shape{
    abstract double calculateArea();
    abstract void getdisplay();
}

class Circle extends Shape{
     @Override
 void getdisplay(){
     System.out.println("The given shape is a Circle. ");
 }
    private double radius;
    public Circle(){
    Scanner sc = new Scanner(System.in);
   System.out.println("Enter the radius of the circle.");
    this.radius = sc.nextDouble();
    }
 @Override
 double calculateArea(){
     double ca = Math.PI*radius*radius;
     System.out.println("Area of the circle is:"+ca);
     return ca;
 }

 double circumference(){
      double cm = 2*Math.PI*radius;
      System.out.println("Circumference of the given circle is:"+cm);
      return cm;
  }
}
