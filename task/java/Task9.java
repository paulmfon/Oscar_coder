public class Factorial {
    public static void main(String[] args) {
        long product = 1;
        for (int number = 1; number <= 10; number++) {
            product *= number;
        }
        System.out.println("Product of first 10 natural numbers: " + product);
    }
}