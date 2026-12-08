import java.io.*;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        int col = sc.nextInt();
        char[][] matrix = new char[row][col];
        Queue<int[]> q = new LinkedList<>();
        boolean[][] vis = new boolean[row][col];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                matrix[i][j] = sc.next().charAt(0);
                if (matrix[i][j] == 'R') {
                    q.add(new int[]{i, j, 0});
                    vis[i][j] = true;
                }
            }
        }
        int[][] diff = {{1, 1}, {-1, -1}, {0, 1}, {1, 0}, {-1, 0}, {0, -1}, {-1, 1}, {1, -1}};
        int ans = -1;
        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];
            int count = curr[2];
            if (matrix[r][c] == 'C') {
                ans = count;
                break;
            }
            for (int[] d : diff) {
                int nr = r + d[0];
                int nc = c + d[1];
                if (nr >= 0 && nc >= 0 && nr < row && nc < col && !vis[nr][nc] && (matrix[nr][nc] == '0' || matrix[nr][nc] == 'C')) {
                    vis[nr][nc] = true;
                    q.add(new int[]{nr, nc, count + 1});
                }
            }
        }
        System.out.println(ans);
    }
}
