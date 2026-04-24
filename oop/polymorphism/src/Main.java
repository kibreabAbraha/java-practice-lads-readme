import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        Animal animal;
        do {
            System.out.print("Enter your choice of Animal 1=Dog, 2= Cat, 0= Exit :");
            choice = scanner.nextInt();
            if (choice == 1) {
                animal = new Dog();
                animal.speak();
            } else if (choice == 2) {
                animal = new Cat();
                animal.speak();
            } else if (choice!=0) {
                System.out.println("Invalid Entry!!");
            }
        }while (choice!=0);
        System.out.println("You Exited the Program!!");
            scanner.close();

    }
}
