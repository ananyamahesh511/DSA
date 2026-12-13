class Solution {
    int util(int[] nums, int t){
        int l = 0;
        int h = nums.length - 1;
        int ans = nums.length;

        while(l <= h){
            int m = (l + h) / 2;

            if(nums[m] >= t){
                ans = m;
                h = m - 1;
            }else{
                l = m + 1;
            }
        }

        return ans;
    }

    public int[] searchRange(int[] nums, int target) {
        int n = nums.length;

        int start = util(nums, target);

        if(start == n || nums[start] != target){
            return new int[]{-1, -1};
        }

        int end = util(nums, target+1) - 1;

        return new int[] {start, end};
    }
}