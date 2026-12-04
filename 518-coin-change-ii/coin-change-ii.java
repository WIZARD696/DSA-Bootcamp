//Memoization
// class Solution {
//     public int change(int amount, int[] coins) {
//         int[][]dp=new int[coins.length][amount+1];
//         for(int[]ar:dp){
//             Arrays.fill(ar,-1);
//         }
//         return helper(coins.length-1,amount,coins,dp);
//     }
//     public int helper(int ind,int target,int []coins,int[][]dp){
//         if(ind==0){
//             return (target%coins[0]==0)?1:0;
//         }
//         if(dp[ind][target]!=-1){
//             return dp[ind][target];
//         }
//         int notTake=helper(ind-1,target,coins,dp);
//         int take=0;
//         if(coins[ind]<=target){
//             take=helper(ind,target-coins[ind],coins,dp);
//         }
//         return dp[ind][target]=take+notTake;
//     }
// }

//Tabulation
// class Solution{
//     public int change(int amount,int []coins){
//         int [][]dp=new int[coins.length][amount+1];
//         for(int target=0;target<=amount;target++){
//             dp[0][target]=(target%coins[0]==0)?1:0;
//         }
//         for(int ind=1;ind<coins.length;ind++){
//             for(int target=0;target<=amount;target++){
//                 int notTake=dp[ind-1][target];
//                 int take=0;
//                 if(target>=coins[ind]){
//                     take=dp[ind][target-coins[ind]];
//                 }
//                 dp[ind][target]=take+notTake;
//             }
//         }
//         return dp[coins.length-1][amount];
//     }
// }

//Space Optimization
class Solution{
    public int change(int amount,int []coins){
        int []prev=new int[amount+1];
        for(int target=0;target<=amount;target++){
            prev[target]=(target%coins[0]==0)?1:0;
        }
        for(int ind=1;ind<coins.length;ind++){
            int[]curr=new int[amount+1];
            for(int target=0;target<=amount;target++){
                int notTake=prev[target];
                int take=0;
                if(target>=coins[ind]){
                    take=curr[target-coins[ind]];
                }
                curr[target]=take+notTake;
            }
            prev=curr;
        }
        return prev[amount];
    }
}