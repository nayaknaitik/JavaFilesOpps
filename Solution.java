import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        scanner.nextLine(); // Consume the leftover newline after reading 't'

        while (t-- > 0) {
            String s = scanner.nextLine();
            int[] counts = new int[26]; // Array to store frequencies for 'A' through 'Z'

            // Count character frequencies
            for (char c : s.toCharArray()) {
                counts[c - 'A']++;
            }

            StringBuilder result = new StringBuilder();

            // Append all 'T's
            for (int i = 0; i < counts['T' - 'A']; i++) {
                result.append('T');
            }
            // Append all 'F's
            for (int i = 0; i < counts['F' - 'A']; i++) {
                result.append('F');
            }
            // Append all 'N's
            for (int i = 0; i < counts['N' - 'A']; i++) {
                result.append('N');
            }

            // Append all other characters (A-Z, excluding F, N, T)
            for (char c = 'A'; c <= 'Z'; c++) {
                if (c != 'T' && c != 'F' && c != 'N') {
                    for (int i = 0; i < counts[c - 'A']; i++) {
                        result.append(c);
                    }
                }
            }
            System.out.println(result.toString());
        }
        scanner.close();
    }
}