// class Solution {
//     public boolean canMakeSubsequence(String str1, String str2) {
//         int j = 0, m = str2.length();
//         if (j>m)    
//           return false ;
//         for (int i=0; i<str1.length(); i++) {
//             char x=str1.charAt(i);
//             char y=str2.charAt(j);
//             char next=(char)((x - 'a' + 1) % 26 + 'a');

//             if (x==y || next==y) {
//                 j++;
//             }
//         }

//         return j==m;
//     }
// }

# In python 
class Solution:
    def canMakeSubsequence(self, s: str, t: str) -> bool:
        if len(s)>len(t):
            return False
        n=len(s)
        c=0 
        m=0
        for ch in t:
            old_c=c
            old_m=m
            if old_c<n and s[old_c]==ch:
                c= max(c, old_c+1)
            if old_m<n:
                c= max(c, old_m+1)
            if old_m<n and s[old_m]==ch:
                m+=1
            if c==n or m==n:
                return True

        return False
