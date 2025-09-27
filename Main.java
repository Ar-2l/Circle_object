class Circle {

    double x,y,z;
    Circle(double  x1,double  y1,double z1) {
      x = x1;
        y = y1;
        z =z1 ;
    }
Circle(double radius){
        x=0;
        y=0;
        z=radius;
}
Circle(){
        x=0;
        y=0;
        z=1.0;
}
    double circumference() {
        return 2*3.14*z;
    }
    double area() {
        return 3.14*z*z;
    }
}
 public class Main{
    public static void main(String[] args) {

        Circle c1 = new Circle(10.0,20.0,30.0);
        Circle c2 = new Circle (10.0);
        Circle c3 = new Circle();
        System.out.println("c1 circumference is: "+c1.circumference()+" and the c1 area is: "+c1.area());
        System.out.println("c2 circumference is: "+c2.circumference()+" and the c2 area is: "+c2.area());
        System.out.println("c3 circumference is: "+c3.circumference()+" and the c3 area is: "+c3.area());








    }
 }