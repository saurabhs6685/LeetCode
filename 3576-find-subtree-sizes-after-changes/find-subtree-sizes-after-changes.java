
import java.util.*;

class Solution {
    public int[] findSubtreeSizes(int[] parent, String s) {

        int n = parent.length;

        List<Integer>[] original = new ArrayList[n];
        List<Integer>[] tree = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            original[i] = new ArrayList<>();
            tree[i] = new ArrayList<>();
        }

        for (int i = 1; i < n; i++) {
            original[parent[i]].add(i);
        }

        int[] last = new int[26];
        int[] prev = new int[n];
        Arrays.fill(last, -1);

        // First DFS: Construct the modified tree
        Stack<Integer> st = new Stack<>();
        st.push(0);

        while (!st.isEmpty()) {

            int node = st.pop();

            if (node < 0) {
                int x = ~node;
                last[s.charAt(x) - 'a'] = prev[x];
                continue;
            }

            int ch = s.charAt(node) - 'a';

            prev[node] = last[ch];

            int newParent = last[ch] == -1
                    ? parent[node]
                    : last[ch];

            if (node != 0) {
                tree[newParent].add(node);
            }

            last[ch] = node;

            st.push(~node);

            for (int child : original[node]) {
                st.push(child);
            }
        }

        // Second DFS: Calculate subtree sizes
        int[] ans = new int[n];
        Arrays.fill(ans, 1);

        List<Integer> order = new ArrayList<>();
        Stack<Integer> stack = new Stack<>();

        stack.push(0);

        while (!stack.isEmpty()) {

            int node = stack.pop();
            order.add(node);

            for (int child : tree[node]) {
                stack.push(child);
            }
        }

        // Process nodes in reverse order
        for (int i = order.size() - 1; i >= 0; i--) {

            int node = order.get(i);

            for (int child : tree[node]) {
                ans[node] += ans[child];
            }
        }

        return ans;
    }
}
