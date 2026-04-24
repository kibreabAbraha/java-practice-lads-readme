//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
         Car car1=new Car("Chevy",2020,"V8");
        Car car2=new Car("Chevy",2026,"V88");

car1.Start();
        System.out.println(car2.engine.type);
        car2.engine.start();


    }
}