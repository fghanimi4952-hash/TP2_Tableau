package tp2;

public class Ex9 {
    public static void main(String[] args) {
        int[][] mat = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int n = mat.length;
        int d1 = 0, d2 = 0;

        for (int i = 0; i < n; i++) {
            d1 += mat[i][i];
            d2 += mat[i][n - i - 1];
        }
        System.out.println("Résultat = " + Math.abs(d1 - d2));
    }
}
