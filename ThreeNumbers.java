public class ThreeNumbers {

public static void main(String[] args) {

int number = highestNumbers (10,20,30);


System.out.println("The highest Number is: " + number);

}

public static int highestNumbers(int firstNumber, int secondNumber, int lastNumber) {


if(firstNumber >= secondNumber && firstNumber >= lastNumber) {


    return firstNumber;

} else if (secondNumber >= firstNumber && secondNumber >= lastNumber) {


    return secondNumber;
}

else {

 return lastNumber;

}

}



}
