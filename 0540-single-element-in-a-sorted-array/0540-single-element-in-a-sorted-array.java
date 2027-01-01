class Solution {
    public int singleNonDuplicate(int[] nums) {
        int l = 0;
        int h = nums.length-1;
        if(nums.length == 1)return nums[0];
        if(nums[l] != nums[l+1])return nums[l];
        if(nums[h] != nums[h-1])return nums[h];

        l = l+1;
        h = h - 1;

        while(l <= h){
            int m = (l+h)/2;
            if(nums[m] != nums[m+1] && nums[m] != nums[m-1]){
                return nums[m];
            }
            else if(m % 2 != 0){
                if(nums[m] == nums[m-1]){
                    l = m + 1;
                }
                else{
                    h = m - 1;
                }
            }
            else{
                if(nums[m] == nums[m-1]){
                    h = m - 1;
                }
                else{
                    l = m + 1;
                }
            }
        }
        return -1;
    }
}