package tp2;

public class Ex4 {
    public static void main(String[] args) {
        int[][] mat = {
            {1, 0, 1, 1},
            {1, 1, 1, 1},
            {0, 1, 1, 1}
        };
        int rows = mat.length, cols = mat[0].length;
        int max = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (mat[i][j] == 1) {
                    int width = cols;
                    for (int k = i; k < rows && mat[k][j] == 1; k++) {
                        int w = 0;
                        while (j + w < cols && mat[k][j + w] == 1) w++;
                        width = Math.min(width, w);
                        max = Math.max(max, width * (k - i + 1));
                    }
                }
            }
        }
        System.out.println("Max rectangle d’1 = " + max);
    }
}

