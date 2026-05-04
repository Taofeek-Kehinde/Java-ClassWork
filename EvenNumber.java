import java.util.Scanner;

public class EvenNumber {

public static void main(String[] args) {

Scanner userInput = new Scanner(System.in);

System.out.print("Enter number from 1 - 100 ");

int number = userInput.nextInt();


if(number % 2 == 0) {

    System.out.println(number + " Even number");

} else {


    System.out.println("Odd");
}


    }
}
