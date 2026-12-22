class Solution {
    public int minDeletion(String s, int k) {
        int[] count=new int[26];
        int n=s.length();
        for(int i=0;i<n; i++) {
        
            count[s.charAt(i) - 'a']++;
        }
        Arrays.sort(count);

        int ans=0;
        for(int i=0;i<26 - k;i++) {
        
            ans+=count[i];
        }
       return ans;
    }
}
