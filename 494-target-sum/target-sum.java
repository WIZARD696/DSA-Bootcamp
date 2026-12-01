//This question is similar to the GFG Partition with Given difference question
class Solution {
  public int findTargetSumWays(int[] arr, int diff) {
      int mod=1000000007;
    int totalSum = 0;
    for (int i = 0; i < arr.length; i++) {
      totalSum += arr[i];
    }
    int target = ((totalSum - diff) / 2);
    if(totalSum<diff||(totalSum-diff)%2!=0){
        return 0;
    }
    int[]prev = new int[target + 1];
    if (arr[0]==0) {
      prev[0] = 2;//this denotes that the target and the ind is currently 0 but there are two ways to count these subsequences
    }
    else{
      prev[0] = 1;
    }
    if (target>=arr[0] && arr[0] != 0) {
      prev[arr[0]] = 1;
    }
    for (int ind = 1; ind < arr.length; ind++) {
        int[]curr=new int[target+1];
      for (int sum = 0; sum <= target; sum++) {
        int notTake = prev[sum];
        int take = 0;
        if (sum >= arr[ind]) {
          take = prev[sum - arr[ind]];
        }
        curr[sum]=(take + notTake) % mod;
      }
      prev=curr;
    }
    return prev[target];
  }
}