class Solution {
     static int last(int[]nums,int target,int n){
          int l = 0;
        int h = n-1;
        int ans = -1;
        while(l <= h){
            int mid = (l+h)/2;
            if(nums[mid] <= target){
                if(nums[mid] == target){
                    ans = mid;
                }
                l = mid + 1;
            }
            else{
                h = mid - 1;
            }
        }
            return ans;
     }
    
     static int first(int[]nums,int target,int n){
        int l = 0;
        int h = n-1;
        int ans = -1;
        while(l <= h){
            int mid = (l+h)/2;
            if(nums[mid] >= target){
                if(nums[mid] == target){
                    ans = mid;
                }
                h = mid-1;
            }
            else{
                l = mid + 1;
            }
        }
            return ans;
     }
    public int[] searchRange(int[] nums, int target) {
        int[]ans = new int[2];
        ans[0] = first(nums,target,nums.length);
        ans[1] = last(nums,target,nums.length);
        return ans;
    }
}