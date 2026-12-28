class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Mark intervals covered by existing working bulbs
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);
                diff[l]++;
                diff[r + 1]--;
            }
        }

        boolean[] visible = new boolean[n];
        int cur = 0;
        for (int i = 0; i < n; i++) {
            cur += diff[i];
            visible[i] = cur > 0;
        }

        // 2. Greedily place additional bulbs (radius 1) on uncovered positions
        int added = 0;
        int i = 0;
        while (i < n) {
            if (visible[i]) {
                i++;
                continue;
            }
            int pos = Math.min(n - 1, i + 1);
            added++;
            i = Math.min(n - 1, pos + 1) + 1;
        }

        return added;
    }
}