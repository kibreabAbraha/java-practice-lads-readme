import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> foods = new ArrayList<>();
        System.out.print("Enter the number of foods: ");
        int numFood = sc.nextInt();
        sc.nextLine();
        double total=0;
        double price1=0;
        double price2=0;
        double price3=0;

        for (int i = 1; i <= numFood; i++) {
            System.out.print("Enter food# " + i + " : ");
            String food = sc.nextLine();
            foods.add(food);

            if (food.equalsIgnoreCase("pizza")){
                 price1 =20.0;
            } else if (food.equalsIgnoreCase("hot dog")){
                price2=10.0;
            }
            else if (food.equalsIgnoreCase("poutine")){
                price3=25.0;
            }
            total=price1 + price2 + price3;

        }
        System.out.println("those are your Chosen Foods: " + foods);
        System.out.println("Your Total : " + total + " $");
    }
    }
