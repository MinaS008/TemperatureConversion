//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {
    public static void main (String[] args) {

        Scanner read = new Scanner(System.in);
        System.out.println("Please input a temperature in Fahrenheit: ");
        int temp = read.nextInt ();
        System.out.println("Temperature in Celsius is " + ((temp - 32)*5/9));
        }
    }
