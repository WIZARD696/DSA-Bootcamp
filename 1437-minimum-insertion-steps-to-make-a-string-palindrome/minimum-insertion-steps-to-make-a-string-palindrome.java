class Solution {
    public int minInsertions(String s) {
        return s.length()-lps(s);
    }
    public int lps(String s) {
        StringBuilder sb=new StringBuilder(s);
        String reverse=sb.reverse().toString();
        int[][]dp=new int[s.length()][s.length()];
        for(int []ar:dp){
            Arrays.fill(ar,-1);
        }
        return lcs(s.length()-1,s.length()-1,s,reverse,dp);
    }

    public int lcs(int i, int j, String text1, String text2, int[][] dp) {
        if (i < 0 || j < 0) {
            return 0;
        }
        if (dp[i][j] != -1) {
            return dp[i][j];
        }
        if (text1.charAt(i) == text2.charAt(j)) {
            return dp[i][j] = 1 + lcs(i - 1, j - 1, text1, text2, dp);
        }
        return dp[i][j] = Math.max(lcs(i - 1, j, text1, text2, dp), lcs(i, j - 1, text1, text2, dp));
    }
}