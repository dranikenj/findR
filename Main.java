import java.util.Random;

public class Main {
    public static void main(String[] args) {

        int[] values = new int[1000];
        Random random = new Random();

        for (int i = 0; i < values.length; i++) {
            values[i] = random.nextInt(10000);
        }

        int result = -1;

        for (int a = 0; a < values.length; a++) {
            for (int b = 0; b < values.length; b++) {
                if (b == a) continue;
                for (int c = 0; c < values.length; c++) {
                    if (c == a || c == b) continue;

                    if (values[a] == values[b] * values[c]
                            && values[a] % 14 == 0
                            && values[a] > result) {

                        result = values[a];
                        System.out.println(result + " = " + values[b] + " * " + values[c]);
                    }
                }
            }
        }

        System.out.println("Максимальное R: " + result);
    }
}
