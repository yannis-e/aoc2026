import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {
        Solution01.main(args);
        Solution02.main(args);
    }
}

class Solution01 {

    public static void main(String[] args) throws IOException {

        int result = 1;

        int[] numbers = Files.readAllLines(Path.of("input.txt"))
                .stream()
                .mapToInt(Integer::parseInt)
                .toArray();

        int[] res = new int[3];

        for (int i = 0; i < 3; i++) {
            int maxcount = 0;

            for (int j = 100; j <= 999; j++) {
                int count = 0;

                for (int n = 0; n < numbers.length; n++) {
                    if (j == numbers[n]) {
                        count++;
                    }
                }

                if (maxcount < count) {
                    maxcount = count;
                    res[i] = j;
                }
            }

            for (int j = 0; j < numbers.length; j++) {
                if (numbers[j] == res[i]) {
                    numbers[j] = 0;
                }
            }

            System.out.println(res[i]);
            result *= res[i];
        }

        System.out.println(result);
    }
}

class Solution02 {

    public static void main(String[] args) throws IOException {

        int result = 1;

        int[] numbers = Files.readAllLines(Path.of("input.txt"))
                .stream()
                .mapToInt(Integer::parseInt)
                .toArray();

        int[] res = new int[3];

        for (int i = 0; i < 3; i++) {
            int lescount = 1000;

            for (int j = 100; j <= 999; j++) {
                int count = 0;

                for (int n = 0; n < numbers.length; n++) {
                    if (j == numbers[n]) {
                        count++;
                    }
                }

                if (count > 0 && lescount > count) {
                    lescount = count;
                    res[i] = j;
                }
            }

            for (int j = 0; j < numbers.length; j++) {
                if (numbers[j] == res[i]) {
                    numbers[j] = 0;
                }
            }

            System.out.println(res[i]);
            result *= res[i];
        }

        System.out.println(result);
    }
}