import java.util.*;

class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            int len = 0;
            int temp = i;

            while (temp > 0) {
                len++;
                temp = temp / 10;
            }
            int temp2 = i;
            int sum = 0;
            while (temp2 > 0) {
                int digit = temp2 % 10;
                sum = sum + ((int) Math.pow(digit, len));
                temp2 = temp2 / 10;
            }

            if (sum == i) {
                System.out.println(i);
            }


        }

    }
}
