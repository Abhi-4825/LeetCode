class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int start = Math.max(0, i - lights[i]);
                int last = Math.min(n - 1, i + lights[i]);
                diff[start]++;
                diff[last + 1]--;
            }
        }

        int count = 0;
        int active = 0;
        int unlit = 0;

        for (int i = 0; i < n; i++) {
            active += diff[i];
            if (active == 0) {
                unlit++;
            } else {
                if (unlit > 0) {
                    count += (unlit + 2) / 3;
                    unlit = 0;
                }
            }
        }

        if (unlit > 0) {
            count += (unlit + 2) / 3;
        }

        return count;
    }
}