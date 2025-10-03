package tp2;

public class Ex2 {
    public static void main(String[] args) {
        int[] t = {2, 4, 3, 5, 6};
        int n = t.length;

        int[] maxGauche = new int[n];
        maxGauche[0] = t[0];
        for (int i = 1; i < n; i++)
            maxGauche[i] = Math.max(maxGauche[i - 1], t[i]);

        int[] minDroite = new int[n];
        minDroite[n - 1] = t[n - 1];
        for (int i = n - 2; i >= 0; i--)
            minDroite[i] = Math.min(minDroite[i + 1], t[i]);

        System.out.print("Pivots : ");
        for (int i = 0; i < n; i++)
            if (maxGauche[i] <= t[i] && t[i] <= minDroite[i])
                System.out.print(t[i] + " ");
    }
}

