import java.util.Scanner;

public class ArrayOfNumber {
  
public static void main(String[] args) {

Scanner inputCollector = new Scanner(System.in);

int[] numbers = new int[10];

for(int counter = 0; counter <10; counter++) {

    System.out.print("Enter number " + ": ");

    numbers[counter] = inputCollector.nextInt();

}

 System.out.print("Result: ");
        for (int counter = 0; counter < numbers.length; counter++) {
            System.out.print(numbers[counter] + ",");


}


}
}


