// // //Recursive approach
// // class Solution {
// //     public int coinChange(int coins[], int sum) {
// //         // code here
// //         int ans=helper(coins,coins.length-1,sum);
// //         return ans==Integer.MAX_VALUE?-1:ans;
// //     }
// //     public int helper(int []coins,int ind,int target){
// //         if(ind==0){
// //             if(target%coins[0]==0){
// //                 return target/coins[0];
// //             }
// //             return Integer.MAX_VALUE;
// //         }
// //         int notTake=0+helper(coins,ind-1,target);
// //         int take=Integer.MAX_VALUE;
// //         if(coins[ind]<=target){
// //             int res=helper(coins,ind,target-coins[ind]);//if the helper returns max value then adding 1 to it makes it a negative number so we have to fix it by conditional statements
// //             if(res!=Integer.MAX_VALUE){
// //                 take=1+res;
// //             }//else take remains the max value
// //         }
// //         return Math.min(take,notTake);
// //     }
// // }


// //Memoization Approach
// class Solution {
//     public int coinChange(int coins[], int sum) {
//         // code here
//         int[][] dp = new int[coins.length][sum + 1];
//         for (int[] ar : dp) {
//             Arrays.fill(ar, -1);
//         }
//         int ans = helper(coins, coins.length - 1, sum, dp);
//         return ans == Integer.MAX_VALUE ? -1 : ans;
//     }

//     public int helper(int[] coins, int ind, int target, int[][] dp) {
//         if (ind == 0) {
//             if (target % coins[0] == 0) {
//                 return target / coins[0];
//             }
//             return Integer.MAX_VALUE;
//         }
//         if (dp[ind][target] != -1) {
//             return dp[ind][target];
//         }
//         int notTake = 0 + helper(coins, ind - 1, target, dp);
//         int take = Integer.MAX_VALUE;
//         if (coins[ind] <= target) {
//             int res = helper(coins, ind, target - coins[ind], dp);//if the helper returns max value then adding 1 to it makes it a negative number so we have to fix it by conditional statements
//             if (res != Integer.MAX_VALUE) {
//                 take = 1 + res;
//             } //else take remains the max value
//         }
//         return dp[ind][target] = Math.min(take, notTake);
//     }
// }

//Tabulation Approach
// class Solution {
//     public int coinChange(int[] coins, int sum) {
//         if (coins.length == 0) return sum == 0 ? 0 : -1;
//         int[][] dp = new int[coins.length][sum + 1];
//         for (int t = 0; t <= sum; t++) {
//             dp[0][t] = t % coins[0] == 0 ? t / coins[0] : Integer.MAX_VALUE;//aise kitne target ke denominations h jo coins[0] se divisible h
//         }
//         for (int ind = 1; ind < coins.length; ind++) {
//             for (int target = 0; target <= sum; target++) {
//                 int notTake = 0 + dp[ ind - 1][ target];
//                 int take = Integer.MAX_VALUE;
//                 if (coins[ind] <= target) {
//                     int res = dp[ ind][target - coins[ind]];//if the helper returns max value then adding 1 to it makes it a negative number so we have to fix it by conditional statements
//                     if (res != Integer.MAX_VALUE) {
//                         take = 1 + res;
//                     } //else take remains the max value
//                 }
//                 dp[ind][target] = Math.min(take, notTake);
//             }
//         }
//         return dp[coins.length-1][sum]==Integer.MAX_VALUE?-1:dp[coins.length-1][sum];
//     }
// }

//Spacce Optimisation Approach
class Solution {
    public int coinChange(int[] coins, int sum) {
        if (coins.length == 0) return sum == 0 ? 0 : -1;
        int[] prev = new int[sum + 1];
        for (int t = 0; t <= sum; t++) {
            prev[t] = t % coins[0] == 0 ? t / coins[0] : Integer.MAX_VALUE;//aise kitne target ke denominations h jo coins[0] se divisible h
        }
        for (int ind = 1; ind < coins.length; ind++) {
            int []curr=new int [sum+1];
            for (int target = 0; target <= sum; target++) {
                int notTake = 0 + prev[target];
                int take = Integer.MAX_VALUE;
                if (coins[ind] <= target) {//prev and curr represents the rows and here we can use the coin multiple times so curr will represent that particular coin again not prev 
                    int res = curr[target - coins[ind]];//if the helper returns max value then adding 1 to it makes it a negative number so we have to fix it by conditional statements
                    if (res != Integer.MAX_VALUE) {
                        take = 1 + res;
                    } //else take remains the max value
                }
                curr[target] = Math.min(take, notTake);
            }
            prev=curr;
        }
        return prev[sum]==Integer.MAX_VALUE?-1:prev[sum];
    }
}