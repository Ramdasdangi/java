package Practice;

import java.util.Scanner;
public class stone1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int M = sc.nextInt();
        int N = sc.nextInt();

        int[] colStones = new int[N];
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                char c = sc.next().charAt(0);
                if (c == '*') {
                    colStones[j]++;
                }
            }
        }
        int K = sc.nextInt();

        int rows = M;
        int cols = N;

        for (int k = 0; k < K; k++) {
            String instruction = sc.next();

            int[] newColStones = new int[rows];

            for (int c = 0; c < cols; c++) {
                int stones = colStones[c];

                for (int r = rows - stones; r < rows; r++) {
                    newColStones[r]++;
                }
            }
            colStones = newColStones;
            int temp = rows;
            rows = cols;
            cols = temp;
        }
        for (int i = 0; i < rows; i++) {
            StringBuilder rowOutput = new StringBuilder();
            for (int j = 0; j < cols; j++) {
                if (i >= rows - colStones[j]) {
                    rowOutput.append('*');
                } else {
                    rowOutput.append('.');
                }

                if (j < cols - 1) {
                    rowOutput.append(' ');
                }
            }
            if (i < rows - 1) {
                System.out.println(rowOutput.toString());
            } else {
                System.out.print(rowOutput.toString());
            }
        }

        sc.close();
    }

}
