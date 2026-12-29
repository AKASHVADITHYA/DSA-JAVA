import java.util.Scanner;

public class Reactangle {
    public static void main(String[] args){

        //taking input from the user
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter one var : ");
        double breadth = sc.nextDouble();
        System.out.println("enter 2nd var : ");
        double width = sc.nextDouble();
        System.out.println("area of reactangle is :");

        double area = breadth * width;
        System.out.println(area);
    }
    
}
