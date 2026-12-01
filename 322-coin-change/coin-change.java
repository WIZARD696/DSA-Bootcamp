// //Recursive approach
// class Solution {
//     public int coinChange(int coins[], int sum) {
//         // code here
//         int ans=helper(coins,coins.length-1,sum);
//         return ans==Integer.MAX_VALUE?-1:ans;
//     }
//     public int helper(int []coins,int ind,int target){
//         if(ind==0){
//             if(target%coins[0]==0){
//                 return target/coins[0];
//             }
//             return Integer.MAX_VALUE;
//         }
//         int notTake=0+helper(coins,ind-1,target);
//         int take=Integer.MAX_VALUE;
//         if(coins[ind]<=target){
//             int res=helper(coins,ind,target-coins[ind]);//if the helper returns max value then adding 1 to it makes it a negative number so we have to fix it by conditional statements
//             if(res!=Integer.MAX_VALUE){
//                 take=1+res;
//             }//else take remains the max value
//         }
//         return Math.min(take,notTake);
//     }
// }
//Memoization Approach
class Solution {
    public int coinChange(int coins[], int sum) {
        // code here
        int [][]dp=new int[coins.length][sum+1];
        for(int []ar:dp){
            Arrays.fill(ar,-1);
        }
        int ans=helper(coins,coins.length-1,sum,dp);
        return ans==Integer.MAX_VALUE?-1:ans;
    }
    public int helper(int []coins,int ind,int target,int[][]dp){
        if(ind==0){
            if(target%coins[0]==0){
                return target/coins[0];
            }
            return Integer.MAX_VALUE;
        }
        if(dp[ind][target]!=-1){
            return dp[ind][target];
        }
        int notTake=0+helper(coins,ind-1,target,dp);
        int take=Integer.MAX_VALUE;
        if(coins[ind]<=target){
            int res=helper(coins,ind,target-coins[ind],dp);//if the helper returns max value then adding 1 to it makes it a negative number so we have to fix it by conditional statements
            if(res!=Integer.MAX_VALUE){
                take=1+res;
            }//else take remains the max value
        }
        return dp[ind][target]=Math.min(take,notTake);
    }
}