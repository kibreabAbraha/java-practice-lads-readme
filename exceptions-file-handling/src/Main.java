import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String filePath="C:\\Users\\kebam\\OneDrive\\Desktop\\test.txt";

        try(BufferedReader keba =new BufferedReader( new FileReader(filePath)) ) {
            String line;
            while ((line = keba.readLine()) != null){
                System.out.println(line);
            }
        }catch (FileNotFoundException e){
            System.out.println("File is not found!");
        }
        catch (IOException e) {
            System.out.println("Could not write!!");
        }


        }
    }
