package tp2;

public class Ex1 {
    public static void main(String[] args) {
        int[] t = {2, 1, 4, 2, 3, 5, 7};
        int maxLen = 1, currentLen = 1;

        for (int i = 1; i < t.length; i++) {
            if (t[i] > t[i - 1]) {
                currentLen++;
                maxLen = Math.max(maxLen, currentLen);
            } else {
                currentLen = 1;
            }
        }
        System.out.println("Résultat = " + maxLen);
    }
}
