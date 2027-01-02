public class ArmstrongNum {
    public static void main(String[] args) {
        int n = 153;
        int count = 0;
        int original = n;
        int sum = 0;
        int temp = n;
        while(temp > 0){
            count++;
            temp = temp /10;
        }
        temp = n;
        while (temp > 0) {
            int digit = temp % 10;
            sum = sum + (int)Math.pow( digit,count);
            temp = temp /10;

            
        }
        if(original == sum){
            System.out.println("it is a armstrong number");
        }
        else{
            System.out.println("not a armstrong number");
        }
    }
    
}
