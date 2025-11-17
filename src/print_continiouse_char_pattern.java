import java.util.Scanner;

public class print_continiouse_char_pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i<=n; i++){
            for (int j = 1; j <= i; j++){
                char ch = (char)('A' + (i - 1 + j - 1) % 26);
                System.out.print(ch);
            }
            System.out.println();
        }
    }
}
