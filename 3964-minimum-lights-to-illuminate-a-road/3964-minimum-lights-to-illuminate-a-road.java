class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        boolean[] aankhKaAndha = new boolean[n];
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] != 0) {
                int v = lights[i];
                int start = Math.max(0, i - v);
                int end = Math.min(n - 1, i + v);

                diff[start]++;
                diff[end + 1]--;
            }
        }

        int active = 0;

        for (int i = 0; i < n; i++) {
            active += diff[i];

            if (active > 0) {
                aankhKaAndha[i] = true;
            }
        }

        int count = 0;
        int i = 0;

        while(i<n){
            if(aankhKaAndha[i]){
                i++;
                continue;
            }

            int pos = Math.min(n-1, i+1);
            count++;

            for(int j =  Math.max(0, pos-1); j<=Math.min(n-1, pos+1); j++){
                aankhKaAndha[j] = true;
            }
            i+=2;
        }

        return count;
    }
}