class MathDemo {

    // a. minimum
    public static int min(int a, int b) {
        return (a < b) ? a : b;
    }

    // b. maximum
    public static int max(int a, int b) {
        return (a > b) ? a : b;
    }

    // c. sum
    public static int sum(int[] args) {
        int total = 0;
        for (int i = 0; i < args.length; i++) {
            total += args[i];
        }
        return total;
    }

    // d. mean
    public static float mean(int[] args) {
        int total = sum(args);
        return (float) total / args.length;
    }

    // e. factorial
    public static int factorial(int n) {
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    // test etmək üçün main
    public static void main(String[] args) {
        System.out.println(min(3, 5)); // 3
        System.out.println(max(3, 5)); // 5

        int[] arr = {1, 2, 3, 4};
        System.out.println(sum(arr)); // 10
        System.out.println(mean(arr)); // 2.5

        System.out.println(factorial(5)); // 120
    }
}