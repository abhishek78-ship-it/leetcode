class Solution {
    public int minLights(int[] l) {
        int n=l.length;
        int[] f=new int[n];
        Arrays.fill(f,-1);
        for(int i=0;i<n;i++){
            if(l[i]>0){
                int left=Math.max(0,i-l[i]);
                int right=Math.min(n-1,i+l[i]);
                f[left]=Math.max(f[left],right);
            }
        }
        int end=-1,cnt=0;
        for(int i=0;i<n;i++){
            end=Math.max(end,f[i]);
            if(i>end){ 
                cnt++;
                end=i+2; 
            }
        }
        return cnt;
    }
}
