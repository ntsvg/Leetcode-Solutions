class Solution {
    public int longestOnes(int[] nums, int k) {
        int n = nums.length;
        int max_ans = 0;
        int l = 0;
        int zero_count = 0;
        for(int r = 0;r<n;r++){
            if(nums[r]==0){
                zero_count++;
            }
            while(zero_count > k){
                if(nums[l]==0){zero_count--;}
                l++;
            }
            max_ans = Math.max(max_ans,r-l+1);
        }
        return max_ans;
    }
}