class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n=nums.length;
        long[] N=new long[n+1];
        long[] c=new long[n+1];

        for (int i=0;i<n;i++) {
            N[i+1]=N[i]+nums[i];
            c[i+1]=c[i]+cost[i];
        }
        long[] lst=new long[n+1];   
        long tc = c[n];
        for (int i=1;i<=n;i++) {
            long best = Long.MAX_VALUE;

            for (int j=0;j<i;j++) {
                long sc=c[i]-c[j];
                long rc=tc-c[j];
                // long cost = N[i] * sc;
                // cost += (long)k * rc;
                // long Cc = lst[j] + cost;
                long Cc=lst[j]+N[i] * sc+ (long) k * rc;

                best=Math.min(best, Cc);
            }
            lst[i]=best;
        }

        return lst[n];
    }
