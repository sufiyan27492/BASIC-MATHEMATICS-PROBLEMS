import java.util.Scanner;

public class print_1_to_n_prime_no {
    public static void isprime(int a) {
        if (a <= 1) {
            System.out.println(a + " not prime");
            return;
        }
        boolean isprime = true;

        for (int i = 2; i < a; i++) {
            if (a % i == 0) {
                isprime = false;
                break;
            }

        }
        if (isprime) {
            System.out.println(a + "  prime");
        } else {
            System.out.println(a + " not prime");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++){
                    isprime(i);

        }
            }

        }




