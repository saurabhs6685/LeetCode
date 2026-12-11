
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] prefix = new int[n + 1];
        int[] suffix = new int[n + 1];

        int j = 0;

        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j == m) {
                prefix[i + 1] = m + 1;
            } else {
                j++;
                prefix[i + 1] = j;
            }
        }

        j = m - 1;
        suffix[n] = m;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j < 0) {
                suffix[i] = -1;
            } else {
                suffix[i] = j;
                j--;
            }
        }

        if (prefix[n] <= m) {
            return true;
        }

        for (int i = 0; i < n; i++) {
            if (prefix[i] <= m &&
                suffix[i + 1] >= 0 &&
                prefix[i] < suffix[i + 1]) {
                return true;
            }
        }

        return false;
    }
}
