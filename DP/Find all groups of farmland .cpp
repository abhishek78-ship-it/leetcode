// class Solution {
// public:
//     vector<vector<int>> findFarmland(vector<vector<int>>& land) {
//         int n=land.size();
//         int m =land[0].size();
//         vector<vector<int>>ans;
//         for(int i =0;i<n;i++){
//             for(int j =0;j<m;j++){
//                 if((land[i][j]==0) || (land[i-1][j]==1 && i>0 ) || (land[i][j-1]==1 && j>0))                      
//                     continue; 
            
//                 int k=i,l=j;
//                 while (k+1<n && land[k+1][l]==0)
//                 k=k+1;
//                 while (l+1<m && land[k][l+1]==0)
//                 l=l+1;
//                 ans.push_back({i,j,k,l}) ;          
//             }
//         }
//         return ans ; 
//     }
// };
        
class Solution {
public:
    vector<vector<int>> findFarmland(vector<vector<int>>& land) {
      vector<vector<int>> ans; 
        int n=land.size();
        int m=land[0].size();        
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(land[i][j]==0)
                    continue;
                if(i>0 && land[i-1][j]==1)
                    continue;
                if(j>0 && land[i][j-1]==1)
                    continue;
                int k=i, l=j;

                while(k+1<n && land[k+1][j]==1)
                    k++;

                while(l+1<m && land[i][l+1]==1)
                    l++;

                ans.push_back({i,j,k,l});
            }
        }
        return ans;
    }
};
