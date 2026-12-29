import java.util.*;
public class Prime3 {
    public static void main(String[] args) {
        //count the prime numbers in the range of 
        Scanner sc = new Scanner(System.in);
        int start = sc.nextInt();
        int end = sc.nextInt();

        for(int i=start;i<=end ; i++){
            boolean isPrime = true;

            if(i<=1){
                isPrime = false;
            }
            else{
                for(int j =2;j<=i/j;j++){
                    if(i% j == 0){
                        isPrime = false;
                        break;
                    }
                }
            }
            if(isPrime){
                System.out.print(i + " ");
            }
        }
        sc.close();
    }
    
}
