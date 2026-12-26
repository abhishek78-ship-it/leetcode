class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] bulb = new int[101];
        for(int b:bulbs) 
        bulb[b]=bulb[b] ^1;

        List<Integer> ans = new ArrayList<>();
        for(int i=1;i<=100;i++)
            if(bulb[i]==1) 
            ans.add(i);

        return ans;
    }
}
