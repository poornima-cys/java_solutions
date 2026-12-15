class Solution {
    private long fun(int index, long dp[], int questions[][]){
        if(index>=questions.length){
            return 0;
        }
        if(dp[index]!=-1){
            return dp[index];
        }
        long take=questions[index][0] + fun(index + questions[index][1] + 1, dp, questions);
        long skip=fun(index + 1, dp, questions);

         return dp[index]= (long)Math.max(skip, take);

    }
    public long mostPoints(int[][] questions) {
        long dp[]=new long[questions.length];
        Arrays.fill(dp, -1);
        return fun(0, dp, questions);
    }
}