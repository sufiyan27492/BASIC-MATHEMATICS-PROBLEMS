import java.util.Scanner;

public class optimus_prime_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n  = sc.nextInt();
        int count = 0;
        boolean isprime = true;
        for (int i = 2; i <= n; i++) {
            isprime = true;
            for (int j = 2; j <= i - 1; j++) {
                if (i % j == 0) {
                    isprime = false;
                    break;
                }
            }
                if (isprime){
                    count++;
                    System.out.println(i);
                }

        }
    }
}
