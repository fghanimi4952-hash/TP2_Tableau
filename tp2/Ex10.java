package tp2;

public class Ex10 {
    public static void main(String[] args) {
        int[][] mat = {
            {8, 1, 6},
            {3, 5, 7},
            {4, 9, 2}
        };
        int sum = 15;
        boolean magique = true;

        for (int i = 0; i < 3; i++) {
            int row = 0, col = 0;
            for (int j = 0; j < 3; j++) {
                row += mat[i][j];
                col += mat[j][i];
            }
            if (row != sum || col != sum) magique = false;
        }

        int diag1 = mat[0][0] + mat[1][1] + mat[2][2];
        int diag2 = mat[0][2] + mat[1][1] + mat[2][0];
        if (diag1 != sum || diag2 != sum) magique = false;

        System.out.println("Matrice magique ? " + magique);
    }
}

