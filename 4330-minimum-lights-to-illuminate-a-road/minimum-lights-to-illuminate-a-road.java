class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int start = Math.max(0, i - lights[i]);
                int end = Math.min(n - 1, i + lights[i]);

                diff[start]++;
                diff[end + 1]--;
            }
        }

        boolean[] covered = new boolean[n];
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += diff[i];
            covered[i] = sum > 0;
        }

        int count = 0;
        int i = 0;

        while (i < n) {
            if (covered[i]) {
                i++;
            } else {
                count++;

                int pos = Math.min(i + 1, n - 1);
                int end = Math.min(n - 1, pos + 1);

                i = end + 1;
            }
        }

        return count;
    }
}