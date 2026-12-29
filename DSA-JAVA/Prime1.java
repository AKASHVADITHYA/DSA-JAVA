import java.util.*;
public class Prime1 {

    public static void main(String[] args) {
        
//checking if the number is a prime or not 
// if yes ---> is prime
//if not or(otherwise) -- >not a prime number

Scanner sc = new Scanner(System.in);
int n = sc.nextInt();

boolean isPrime = true;

if(n <= 1){
    isPrime = false;
}
else{
    for(int i=2;i< n;i++){
        if(n % i ==0){
            isPrime = false;
            break;
        }
    }
}
    if (isPrime){
        System.out.println(n + "it is  prime number");
    }
    else{
        System.out.println(n + "it is not prime");
    }
    sc.close();


    }
    
}
