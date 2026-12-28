class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }
        boolean[] visible = new boolean[n];
        int count = 0;
        for (int i = 0; i < n; i++) {
            count += diff[i];
            visible[i] = count > 0;
        }
        int answer = 0;
        int i = 0;
        while (i < n) {
            if (visible[i]) {
                i++;
            } else {
                int position = Math.min(i + 1, n - 1);
                answer++;
                for (int j = Math.max(0, position - 1);
                     j <= Math.min(n - 1, position + 1); j++) {
                    visible[j] = true;
                }
                i++;
            }
        }
        return answer;
    }
}