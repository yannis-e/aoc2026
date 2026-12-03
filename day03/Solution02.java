import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Solution02 {
  public static void main(String[] args) throws IOException {

        List<String> lines = Files.readAllLines(Path.of("input.txt"));

        int[][] map = new int[lines.size()][lines.get(0).length()];

        int squares = 0;

        for (int y = 0; y < lines.size(); y++) {
            for (int x = 0; x < lines.get(y).length(); x++) {

                char c = lines.get(y).charAt(x);

                map[y][x] = (c == '#') ? 1 : 0;
            }
        }

        for (int y = 0; y < map.length - 1; y++) {
            for (int x = 0; x < map[y].length - 1; x++) {
                if(map[y][x] == 1) {
                    for(int d = 1; d < map[y].length - x; d++) {
                        if(map[y][x+d] == 1) {
                            if(!(y+d >= map.length || x+d >= map[y].length)) {
                                if(map[y+d][x] == 1 && map[y+d][x+d] == 1) {
                                    squares++;
                                }
                            }
                        }
                    }
                }    
            }
        }

        System.out.print(squares);
    }
}