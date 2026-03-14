public class BinaryTriangle {

    public static void main(String[] args) {

        int rows = 6;

        for (int i = 1; i <= rows; i++) {

            int value = i % 2;   // decide starting number (1 or 0)

            for (int j = 1; j <= i; j++) {

                System.out.print(value);

                if (j < i) {
                    System.out.print(" ");
                }

                // alternate between 1 and 0
                value = (value == 1) ? 0 : 1;
            }

            System.out.println();
        }
    }
}