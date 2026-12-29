import java.util.*;;
public class Temperature {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

            System.out.print("enter celsius no. : ");

        double Celius = sc.nextInt();
        double Fahreant = (Celius * 9 /5 ) + 32;

        System.out.println("Fahereheit =  " + Fahreant);
    }


    
}
