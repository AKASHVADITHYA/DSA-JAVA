import  java.util.*;;
public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number : ");
        int n = sc.nextInt();
        //int n = 121;
        int orginal = n;
        int rev = 0;
        //while(n > 0){
        for(int i =1 ;i<=n;i++){
            int digit = n % 10;
            rev = rev * 10 + digit;
            n = n /10;
        }
        if(orginal == rev){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not a Palindrome");
        }
    }
    
}
