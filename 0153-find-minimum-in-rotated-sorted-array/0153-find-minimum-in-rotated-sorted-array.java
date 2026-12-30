class Solution {
    public int findMin(int[] arr) {
        int l = 0;
        int target = 5000;
        int h = arr.length-1;
        while(l <= h){
            int m = (l+h)/2;
            if(arr[l] <= arr[m]){
                target = Math.min(target,arr[l]);
                l = m + 1;
            }
            else{
                target = Math.min(target,arr[m]);
                h = m - 1;
            }

        }
        return target;
    }
}