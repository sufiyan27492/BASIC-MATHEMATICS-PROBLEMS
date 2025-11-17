public class prime_or_not {
    public static void main(String[] args) {
        int n = 8;

        if (n <= 1) {
            System.out.println(false);
            return;
        }
        boolean isprime = true;

        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                isprime = false;
                break;
            }

        }
        if (isprime) {
            System.out.println(isprime + " " + n + " is prime");
        } else {
            System.out.println(isprime + " " + n  +" is not a prime");
        }
    }
}
