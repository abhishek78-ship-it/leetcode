class Solution{
    public long appealSum(String s){

        int[] last= new int [26];
        long r =0; 
        int n=s.length();

        for(int i=0;i<n;i++){
            int  p=i+1;
            last[s.charAt(i)-'a']=p;

            for (int j:last){
                r+=j;
            }
        }
        return r; 
    }
}
