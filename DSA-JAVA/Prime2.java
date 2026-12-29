import java.util.*;
public class Prime2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Why do we use i <= n / i?
        // Normally, we check from 2 to n-1.

        // But checking all those numbers is unnecessary.

        // We only need to check divisors up to the square root of n.


        int n = sc.nextInt();

        boolean isPrime = true;
        if(n<=1){
            isPrime = false;
        }
        else{
            for(int i=2;i<=n/i;i++){
                if(n % i == 0){
                    isPrime =false;
                    break;
                }
            }
        }
        if (isPrime){
            System.out.println(n + " : is a prime number");
        }
        else{
            System.out.println(n + " : is not a prime number");
        }
        sc.close();

    }

    
}
