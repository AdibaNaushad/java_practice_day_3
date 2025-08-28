import java.util.Scanner;

public class si {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter  principal ");

        int pri = sc.nextInt();

        System.out.println("Enter  rate ");

        int rate = sc.nextInt();

        System.out.println("Enter  time ");

        int time = sc.nextInt();

        int amount = (pri*rate*time);

        System.out.println("The amount is "+amount/100);

        
    }
    
}
