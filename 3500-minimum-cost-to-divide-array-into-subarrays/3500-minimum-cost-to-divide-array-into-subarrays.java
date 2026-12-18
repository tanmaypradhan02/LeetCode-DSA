
class Solution {

    long[] xs, m, b;
    boolean[] used;
    long INF = Long.MAX_VALUE / 4;

    void insert(int node, int l, int r, long nm, long nb) {
        if (!used[node]) {
            used[node] = true;
            m[node] = nm;
            b[node] = nb;
            return;
        }

        int mid = (l + r) / 2;

        boolean leftBetter =
            nm * xs[l] + nb < m[node] * xs[l] + b[node];

        boolean midBetter =
            nm * xs[mid] + nb < m[node] * xs[mid] + b[node];

        if (midBetter) {
            long temp = m[node];
            m[node] = nm;
            nm = temp;

            temp = b[node];
            b[node] = nb;
            nb = temp;
        }

        if (l == r) return;

        if (leftBetter != midBetter) {
            insert(node * 2, l, mid, nm, nb);
        } else {
            insert(node * 2 + 1, mid + 1, r, nm, nb);
        }
    }

    long query(int node, int l, int r, int pos) {
        long ans = used[node]
            ? m[node] * xs[pos] + b[node]
            : INF;

        if (l == r) return ans;

        int mid = (l + r) / 2;

        if (pos <= mid) {
            return Math.min(ans,
                query(node * 2, l, mid, pos));
        } else {
            return Math.min(ans,
                query(node * 2 + 1, mid + 1, r, pos));
        }
    }

    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] s = new long[n + 1];
        long[] c = new long[n + 1];

        for (int i = 0; i < n; i++) {
            s[i + 1] = s[i] + nums[i];
            c[i + 1] = c[i] + cost[i];
        }

        long[] prev = new long[n + 1];
        long[] curr = new long[n + 1];

        java.util.Arrays.fill(prev, INF);
        prev[0] = 0;

        long answer = INF;

        for (int t = 1; t <= n; t++) {
            java.util.Arrays.fill(curr, INF);

            int size = n - t + 1;

            xs = new long[size];

            for (int i = t; i <= n; i++) {
                xs[i - t] = s[i] + (long) k * t;
            }

            m = new long[4 * size + 5];
            b = new long[4 * size + 5];
            used = new boolean[4 * size + 5];

            for (int i = t; i <= n; i++) {
                int j = i - 1;

                if (prev[j] != INF) {
                    insert(1, 0, size - 1, -c[j], prev[j]);
                }

                long best = query(1, 0, size - 1, i - t);

                if (best != INF) {
                    long x = xs[i - t];
                    curr[i] = x * c[i] + best;
                }
            }

            answer = Math.min(answer, curr[n]);

            long[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return answer;
    }
}
