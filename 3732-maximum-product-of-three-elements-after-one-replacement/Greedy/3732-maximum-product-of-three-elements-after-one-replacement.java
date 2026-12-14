class Solution {
    public long maxProduct(int[] nums) {
       long max=0;
       long smax=0;
       for(int i:nums){
           long s=Math.abs((long)i);
           if (s>max){
            smax=max;
            max=s;
           }
           else if (s>smax){
            smax=s;
           }
       }
       return max*smax*100000L;   

        
    }
}
