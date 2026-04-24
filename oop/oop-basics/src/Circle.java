import java.util.Scanner;

public class Circle extends Shape{
    //Scanner scanner=new Scanner(System.in);
    double raduis;
    Circle(double raduis){
        this.raduis=raduis;
    }
@Override
    double area(){
    return Math.PI*raduis*raduis;
}
}
