//import java.util.*;
public class Prime4 {
    public static void main(String[] args) {
        // print the prime from to from>>>
        //Scanner sc = new Scanner(System.in);
        
       // int n = sc.nextInt();
        int count = 0;
        for(int n =2;n<=20;n++){
            boolean isPrime = true;
            for(int i=2;i<= n / i;i++){
                if(n % i == 0){
                isPrime = false;
                break;
                }
            }  
                if (isPrime){
            count++;
        }
        }
    
    
        System.out.println(count);
    }
    
}
