import java.util.Scanner;

public class print_num_pattern_3 {
    public static void main(String[] args) {
        int n = 5;
        int first = 0;
        int second = 1;
        int third;
        for (int i = 1; i <= n; i++){
            for (int j = 1; j<= i; j++){
                System.out.print(first + " ");
                third = first + second;
                first = second;
                second = third;
            }
            System.out.println();
        }

    }
    }
