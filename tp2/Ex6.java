package tp2;

public class Ex6 {
    public static void main(String[] args) {
        int[] t = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int maxSoFar = t[0], maxEndingHere = t[0];

        for (int i = 1; i < t.length; i++) {
            maxEndingHere = Math.max(t[i], maxEndingHere + t[i]);
            maxSoFar = Math.max(maxSoFar, maxEndingHere);
        }

        System.out.println("Somme maximale = " + maxSoFar);
    }
}
