class Solution {
    public int minimumAverageDifference(int[] nums) {
        long s=0;
        long k=0;
        for(int i: nums){
            s+=i;
        }
        int n=nums.length;
        long m=1000000;
        int ind=-1;
        long a=0;
        for(int i=0;i<n;i++){
            k+=nums[i];
            s-=nums[i];
            if(n-i-1!=0){
                a=Math.abs((k/(i+1))-(s/(n-i-1)));
            }else{
                a=Math.abs(k/(i+1));
            }
            if(m>a){
                m=a;
                ind=i;
            }
        }
        return ind;
    }
}
