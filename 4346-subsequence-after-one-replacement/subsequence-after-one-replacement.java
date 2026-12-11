
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] left = new int[n + 1];
        int[] right = new int[n + 1];

        java.util.Arrays.fill(left, m);
        java.util.Arrays.fill(right, -1);

        left[0] = -1;
        int j = 0;

        for (int i = 1; i <= n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i - 1)) {
                j++;
            }

            if (j == m) break;

            left[i] = j++;
        }

        if (left[n] != m) return true;

        right[n] = m;
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }

            if (j < 0) break;

            right[i] = j--;
        }

        for (int i = 0; i < n; i++) {
            if (left[i] != m &&
                right[i + 1] != -1 &&
                left[i] + 1 < right[i + 1]) {
                return true;
            }
        }

        return false;
    }
}
