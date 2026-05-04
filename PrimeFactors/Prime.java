import java.util.Scanner;

public class Prime {

public static void main(String[] args) {

Scanner inputCollector = new Scanner(System.in);

System.out.print("Enter a prime number: ");

int primeNumber = inputCollector.nextInt();
int sum = 0;
int primeFactor = primeNumber;
// trying to check for factor 2 first and 3

while(primeNumber % 2 == 0) {
    System.out.print(2 + " ");
    sum+=2;
    primeNumber /=2; 

}

for(int factor = 3; factor <= primeFactor; factor+=2 ) {

 while (primeNumber % factor == 0) {
                System.out.print(factor + " ");
                sum += factor;
                primeNumber /= factor;
            }




// Trying to do for the 1

//for( int lastFactor = 1; lastFactor <= primeFactor; lastFactor+=1) {
//
//while (primeNumber % lastFactor == 1){
//
//    System.out.println(lastFactor + " ");
//    sum += primeNumber;
//    primeNumber /= lastFactor;
//BUy 
//}

//}

System.out.println("The sum is: " + sum);
}

}

}

