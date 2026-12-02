import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Solution02 {
  public static void main(String[] args) {
    int steps = 0;
    try (BufferedReader br = new BufferedReader(new FileReader("input.txt"))) {
      String line;
      int curNum = 0;
      char[] order = {'r', 'v', 'b', 'g', 'y', 'o'};

      while ((line = br.readLine()) != null) {

        char[] reordered = new char[line.length()];
        int index = 0;

        for(char n : order) {
            int count = line.length() - line.replace(String.valueOf(n), "").length();
            for(int i = 0; i < count; i++) {
                reordered[index] = n;
                index++;
            }
        }

        line = new String(reordered);

        for(int i = 0; i < line.length(); i++) {
            int nextNum = 0;
            switch(line.charAt(i)) {
                case 'r':
                    nextNum = 0;
                    break;
                case 'o':
                    nextNum = 1;
                    break;
                case 'y':
                    nextNum = 2;
                    break;
                case 'g':
                    nextNum = 3;
                    break;
                case 'b':
                    nextNum = 4;
                    break;
                case 'v':
                    nextNum = 5;
                    break;
            }

            if(nextNum > curNum) {
                steps += nextNum - curNum;
            } else {
                steps += (6 - curNum) + nextNum;
            }
            
            curNum = nextNum;

        }
      }
    } catch (IOException e) {
      System.out.println("Error reading file.");
    }
    System.out.print(steps);
  }
}