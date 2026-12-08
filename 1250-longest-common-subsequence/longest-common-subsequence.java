//Memoization Approach
// class Solution {
//     public int longestCommonSubsequence(String text1, String text2) {
//         int [][]dp=new int[text1.length()][text2.length()];
//         for(int []ar:dp){
//             Arrays.fill(ar,-1);
//         }
//         return helper(text1.length()-1,text2.length()-1, text1 ,text2,dp);
//     }

//     public int helper(int i,int j,String s1 ,String s2,int[][]dp){
//         if(i<0||j<0){
//             return 0;
//         }
//         if(dp[i][j]!=-1){
//             return dp[i][j];
//         }
//         if(s1.charAt(i)==s2.charAt(j)){
//         return dp[i][j]=1+helper(i-1,j-1,s1,s2,dp);
//         }

//         return dp[i][j]=Math.max(helper(i-1,j,s1,s2,dp),helper(i,j-1,s1,s2,dp));
//     }
// }
// }

//Tabulation Approach
class Solution {
    //here we are using the -1 case return 0 on dp[0][0] so we here use 1 based indexing remember!!
    public int longestCommonSubsequence(String text1, String text2) {
        int n = text1.length();
        int m = text2.length();
        int[][] dp = new int[text1.length()+1][text2.length()+1];
        for (int i = 0; i <= n; i++) {
            dp[i][0] = 0;
        }
        for (int j = 0; j <= m; j++) {
            dp[0][j] = 0;
        }
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (text1.charAt(i-1) == text2.charAt(j-1)) {//but string uses 0 based indexing so we have to treat the 0 as 1st element
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                }

                else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[n][m];
    }
}
