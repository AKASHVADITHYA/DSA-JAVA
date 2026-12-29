import  java.util.*;
public class SimpleIntrest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principle amount : ");
        double princ = sc.nextDouble();

        System.out.println("enter the time peroid : ");

        double time = sc.nextDouble();

        System.out.println("enter the rate of interset : ");

        double rate = sc.nextDouble();

        System.out.println("the simple interst is :");

        double simpleinterest = (princ * time * rate) / 100;

        System.out.println("simple interst is = " + simpleinterest);

        System.out.println("what is the total amount : ");
        double totalAmount = princ + simpleinterest;

        System.out.println(totalAmount);

    }
    
}
