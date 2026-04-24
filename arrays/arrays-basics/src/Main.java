import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        String[] questions={"what is your name?","how old r you?","wht Are you doing ? ","whats your plan?"};
        String[][]options={{"1.keba","2.josi","3.senu","4.raru"}, {"1.30","2.70","3.34","4.50"},
                            {"1.I am eating","2.I am sleeping","3.I am praying","4.I am studying"},
                              {"1.To be soft.devo","2.To be footballer","3.civil eng","4.Dreamer"}};
        int[] answer={1,3,4,1};
        int score=0;
        int guess;
        System.out.println("********************");
        System.out.println("Welcome to the game");
        System.out.println("********************");
        for (int i=0;i< questions.length;i++){
                System.out.println(questions[i]);
                for (String option:options[i]){
                    System.out.println(option);
                }
            System.out.print("Enter Your Guess:");
                guess=scanner.nextInt();
                if (guess==answer[i]){
                    System.out.println("Correct Ans");
                    score++;
                }
                else {
                    System.out.println("Worng Ans");
                }
            }
        System.out.println("Congratulation ur score is " + score + " out of " + questions.length);
        }


          }






