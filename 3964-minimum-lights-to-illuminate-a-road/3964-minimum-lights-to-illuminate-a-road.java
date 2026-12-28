
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n + 1];

        // Step 1: Mark existing bulb coverage
        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        // Step 2: Prefix sum + Greedy
        int count = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            count += diff[i];

            // If position is not illuminated
            if (count == 0) {
                ans++;

                // New bulb covers i, i+1, i+2
                diff[i + 1]++;
                diff[Math.min(n, i + 3)]--;
            }
        }

        return ans;
    }
}
