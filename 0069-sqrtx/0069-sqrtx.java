class Solution {
    public int mySqrt(int x) {
        long l = 0;
        long h = x;
        long ans = Integer.MAX_VALUE;
        while (l <= h) {
             long m = (long)(l+1+h)/2;
            if ((long)m * m > x) {
                h = m - 1;
            } else {
                   ans = m;
                   l = m + 1;
                   if(l*l >= x){
                    if(l*l == x){
                        return (int)l;
                    }
                    return (int)ans;
                   }
            }
        }
        return (int)ans;
    }
}