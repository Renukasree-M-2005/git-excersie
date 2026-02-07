public class ArrayExample {

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};
        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            sum = sum + numbers[i];
        }

        System.out.println("Array Elements:");
        for (int n : numbers) {
            System.out.print(n + " ");
        }

        System.out.println("\nSum of array elements = " + sum);
    }
}
