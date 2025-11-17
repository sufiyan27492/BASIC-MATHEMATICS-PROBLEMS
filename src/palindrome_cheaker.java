import java.util.Scanner;

public class palindrome_cheaker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int orignal = n;
        int reverse = 0;
        int l = 0;
        while(n > 0){
        l = n % 10;
        reverse = reverse * 10 + l;
        n = n / 10;
        }
        if (reverse == orignal){
            System.out.println("true");
        }else {
            System.out.println("false");
        }

    }
}
