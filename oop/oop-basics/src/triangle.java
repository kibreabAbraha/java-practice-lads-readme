public class triangle extends Shape {
    double height;
    double base;
triangle(double height,double base){
    this.height=height;
    this.base=base;
}
    @Override
    double area() {
        return height*base;
    }
}
