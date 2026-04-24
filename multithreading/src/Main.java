//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

Thread thread=new Thread(new MyRunnable("Amen"));
        Thread thread1=new Thread(new MyRunnable("Halelluya"));
        System.out.println("GAME STARTS!");
        thread.start();
        thread1.start();
        try {
            thread1.join();
            thread.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread Interrupted ");
        }
        System.out.println("GAME OVER!");


        }
    }