import java.util.Scanner;

public class ncr {
    static int factorial (int n){
        int fact = 1;
        for (int i = 1; i<=n; i++){
            fact = fact * i;
        }
        return fact;
    }
    static int ncr (int n, int r){
        int num = factorial(n);
        int den = factorial(r) * factorial(n - r);
        return num / den;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = sc.nextInt();
        int result = ncr(n, r);
        System.out.println(result);
    }
}
