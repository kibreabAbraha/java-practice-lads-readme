import java.util.Scanner;

public class Main {
   static Scanner scanner=new Scanner(System.in);
    public static void main(String[] args){
        int choice;
        double balance=0;
        boolean isRunning= true;
        while (isRunning){
        System.out.println("***********************");
        System.out.println("WELCOME TO THE BANKING");
        System.out.println("***********************");
            System.out.println("1.SHOW BALANCE");
            System.out.println("2.Deposit Amount:");
            System.out.println("3.Withdraw :");
            System.out.println("4.Exit:");
        System.out.print("Enter Your choices(1-4):");
        choice= scanner.nextInt();
        switch (choice) {
            case 1 -> showbalance(balance);
            case 2 -> balance+=deposite();
            case 3 ->balance-=withdraw(balance);
            case 4 -> isRunning = false;
            default -> System.out.println("INVALID INPUT!");
        }
            System.out.println();
        }
        System.out.println("Thank you Have a bLessed Day!!!!");
        scanner.close();
    }
    static void showbalance(double balance){
        System.out.printf("$%.2f is current balance",balance);
           }
           static double deposite(){
        double amount;
               System.out.print("Enter the amount deposited: ");
        amount=scanner.nextDouble();
        if (amount<0){
            System.out.println("Amount cant be Negative!");
            return 0;
        }
        else {
            return amount;

        }
    }
    static double withdraw(double balance) {
        double amount;
        System.out.print("Enter amount to withdraw: ");
        amount = scanner.nextDouble();
        if (amount> balance) {
            System.out.println("Insufficent Amount:");
            return 0;
        }
         else if (amount< 0){
                System.out.println("Withdraw cant be Negative ");
                return 0;
            }

        else {
            return amount;
        }
    }

}

