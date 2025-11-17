import java.util.Scanner;

public class odd_num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= n; i+=2){
            if (i % 2 != 0){
                System.out.print(i+",");
            }
        }
    }
}
