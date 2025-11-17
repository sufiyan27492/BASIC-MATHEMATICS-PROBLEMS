public class fibonacci_series {
    public static void main(String[] args) {
//        int n = 7;
//        int f =1;
//        int s =1;
//        int t;
//        for (int i = 1; i <= n; i++){
//            System.out.println(f);
//            t = f + s;
//            f = s;
//            s = t;
//        }
        int n = 5;
        int first = 1;
        int second = 1;
        int third;
        System.out.print(first+ " ");
        System.out.print(second+ " ");
       for (int i = 1; i <= n; i++){
            third = first + second;
            System.out.print(third + " ");
            first = second;
            second = third;
        }

    }
}
