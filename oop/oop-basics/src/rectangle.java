public class rectangle extends Shape {
    double length;
    double width;
    rectangle(double length,double width){
        this.width=width;
        this.length=length;
    }
    @Override
    double area(){
        return length*width;
    }
}
