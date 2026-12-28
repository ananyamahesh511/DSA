class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] da = new int[n+1];

        for(int i=0; i<n; i++){
            if(lights[i] > 0){
                int min = Math.max(0, i - lights[i]);
                int max = Math.min(lights.length-1, i + lights[i]);

                da[min] += 1;
                da[max+1] -= 1;
            }
        }

        int running_sum = 0;
        int cnt = 0;
        int res = 0;

        for(int i=0; i<n; i++){
            running_sum += da[i];

            if(running_sum == 0){
                cnt++;
            }else{
                res += (cnt + 2) / 3;
                cnt = 0;
            }
        }
        res += (cnt + 2) / 3;

        return res;
    }
}