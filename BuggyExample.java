public class BuggyExample {

    public static int divide(int a, int b) {

        if (b == 0) {
            return -1;
        }

        return a / b;
    }

    public static void main(String[] args) {

        int result = divide(10, 0);

        System.out.println("Result: " + result);
    }
}
