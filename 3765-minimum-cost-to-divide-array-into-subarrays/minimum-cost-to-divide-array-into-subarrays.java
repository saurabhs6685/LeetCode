
class Solution {
    class Line {
        long m, b;

        Line(long m, long b) {
            this.m = m;
            this.b = b;
        }

        long get(long x) {
            return m * x + b;
        }
    }

    class LiChao {
        Line[] tree;
        long[] x;
        int n;

        LiChao(long[] x) {
            this.x = x;
            this.n = x.length;
            tree = new Line[4 * n];
        }

        void add(Line line) {
            insert(1, 0, n - 1, line);
        }

        void insert(int node, int l, int r, Line line) {
            if (tree[node] == null) {
                tree[node] = line;
                return;
            }

            int mid = (l + r) / 2;

            boolean left = line.get(x[l]) < tree[node].get(x[l]);
            boolean middle = line.get(x[mid]) < tree[node].get(x[mid]);

            if (middle) {
                Line temp = tree[node];
                tree[node] = line;
                line = temp;
            }

            if (l == r) return;

            if (left != middle) {
                insert(node * 2, l, mid, line);
            } else {
                insert(node * 2 + 1, mid + 1, r, line);
            }
        }

        long query(int idx) {
            return query(1, 0, n - 1, idx);
        }

        long query(int node, int l, int r, int idx) {
            long ans = Long.MAX_VALUE / 4;

            if (tree[node] != null) {
                ans = tree[node].get(x[idx]);
            }

            if (l == r) return ans;

            int mid = (l + r) / 2;

            if (idx <= mid) {
                return Math.min(ans,
                    query(node * 2, l, mid, idx));
            } else {
                return Math.min(ans,
                    query(node * 2 + 1, mid + 1, r, idx));
            }
        }
    }

    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] p = new long[n + 1];
        long[] c = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            p[i] = p[i - 1] + nums[i - 1];
            c[i] = c[i - 1] + cost[i - 1];
        }

        long INF = Long.MAX_VALUE / 4;

        long[] prev = new long[n + 1];
        long[] curr = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            prev[i] = INF;
        }

        prev[0] = 0;

        long answer = INF;

        for (int m = 1; m <= n; m++) {
            java.util.Arrays.fill(curr, INF);

            LiChao lichao = new LiChao(
                java.util.Arrays.copyOfRange(p, 1, n + 1)
            );

            for (int r = m; r <= n; r++) {
                int l = r - 1;

                if (prev[l] < INF) {
                    long slope = -c[l];
                    long intercept = prev[l] - k * c[l];

                    lichao.add(new Line(slope, intercept));
                }

                long best = lichao.query(r - 1);

                curr[r] = p[r] * c[r] + best;
            }

            if (curr[n] < INF) {
                answer = Math.min(
                    answer,
                    curr[n] + (long) k * m * c[n]
                );
            }

            long[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return answer;
    }
}
