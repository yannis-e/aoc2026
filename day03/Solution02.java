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
                    // Normale Quadrate
                    for(int d = 1; d < map[y].length - x; d++) {
                        if(map[y][x+d] == 1) {
                            if(!(y+d >= map.length || x+d >= map[y].length)) {
                                if(map[y+d][x] == 1 && map[y+d][x+d] == 1) {
                                    squares++;
                                }
                            }
                        }
                    }

                    // Rotierte Quadrate 
                    for (int dy = 1; dy < map.length - y; dy++) {
                        for (int dx = 1; dx < map[y].length - x; dx++) {
                            if(map[y+dy][x+dx] == 1) {
                                int[] xCorners = new int[4];
                                int[] yCorners = new int[4];

                                xCorners[0] = x;
                                yCorners[0] = y;

                                xCorners[1] = x + dx;
                                yCorners[1] = y + dy;

                                xCorners[2] = x - dy;
                                yCorners[2] = y + dx;

                                xCorners[3] = x + dx - dy;
                                yCorners[3] = y + dx + dy;

                                boolean isSquare = true;

                                for (int n = 0; n < 4; n++) {
                                    int cx = xCorners[n];
                                    int cy = yCorners[n];

                                    if (cx < 0 || cx >= map[0].length ||
                                        cy < 0 || cy >= map.length ||
                                        map[cy][cx] != 1) {

                                        isSquare = false;
                                        break;
                                    }
                                }
                                if (isSquare) {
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