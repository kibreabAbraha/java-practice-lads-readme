import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            String respo;
            do {
                System.out.print("Enter the day or (exit to quit the game) :");
            respo = scanner.nextLine().toUpperCase();
            if (respo.equals("EXIT")){
                System.out.println("You exited the game!");
                break;}
            Day day = Day.valueOf(respo);
            switch (day) {
                case MONDAY, TUESDAY, WEDNSDAY, THURSDAY, FRIDAY -> System.out.print("Weekdays you work!\n");
                case SATURDAY -> System.out.print("You play soccer!\n");
                case SUNDAY -> System.out.print("You must go church!\n");
            }}while (true);
             scanner.close();
    }
    }

