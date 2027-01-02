class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int candidate1 = nums[0];
        int candidate2 = -1;
        int count1 = 1;
        int count2 = 0;
        for(int i = 1;i<nums.length;i++){
            if(nums[i] == candidate1){
                count1++;
            }
            else if(nums[i]==candidate2){
                count2++;
            }
            else if(count1 == 0){
                candidate1 = nums[i];
                count1 = 1;
            }
            else if(count2 == 0){
                candidate2 = nums[i];
                count2 = 1;
            }
            else{
                count1--;
                count2--;
            }
        }
        //Verification purpose
        List<Integer> list = new ArrayList<>();
        int count1_1 = 0;
        int count2_1 = 0;
        for(int num:nums){
            if(num == candidate1){
                count1_1++;
            }
            else if(num == candidate2){
                count2_1++;
            }
        }
        if(count1_1 > nums.length/3){
            list.add(candidate1);
        }
        if(count2_1 > nums.length/3){
            list.add(candidate2);
        }
        return list;
    }
}