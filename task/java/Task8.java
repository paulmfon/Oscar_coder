public class SumNaturalNumbers {
    public static void main(String[] args) {
        int number = 50;
       
        int sumFormula = (number * (number + 1)) / 2;
        System.out.println("Sum using formula: " + sumFormula);

        
        int sumLoop = 0;
        for (int count = 1; count <= number; count++) {
            sumLoop += count;
        }
        System.out.println("Sum using loop: " + sumLoop);
    }
}