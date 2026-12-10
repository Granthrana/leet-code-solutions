class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        int[] b=nums.clone();
        Arrays.sort(b);
        int m=0;
        for(int x : b){
            if(m==0 || b[m-1] !=x)
                b[m++]=x;
        }
        int[][] dp=new int[n+1][m+1];
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(nums[i-1]==b[j-1])
                    dp[i][j]=1+dp[i-1][j-1];
                else
                    dp[i][j] =Math.max(
                        dp[i-1][j],
                        dp[i][j-1]);
            }
        }
        return dp[n][m];
    }
}
