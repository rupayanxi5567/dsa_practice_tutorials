package dp_qns;

public class RodCuttingProblem {
    static void main(String[] args) {
        int [] a = {2,5,7,8,10};
        int n=5;
        int ind = a.length;

        System.out.println(helperRodCuttingProblem(a,n,ind-1));;

        int [][] dp = new int[ind][n+1];
        System.out.println(helperRodCuttingProblemTopDown(a,n,ind-1,dp));;

        int [][] dp1 = new int[ind][n+1];
        System.out.println(helperRodCuttingProblemBottomUp(a,n,ind,dp1));;
    }

    private static int helperRodCuttingProblemBottomUp(int[] a, int n, int ind, int[][] dp1) {
        for(int i=0;i<=n;i++){
            dp1[0][i] = a[0] * i;
        }

        for(int i=1;i<ind;i++){
            for(int j=0;j<=n;j++){
                int notTake = dp1[i-1][j];
                int take = Integer.MIN_VALUE;
                int rodLength = i+1;
                if(rodLength <= j){
                    take = a[i] + dp1[i][j-rodLength];;
                }
                dp1[i][j] = Math.max(take,notTake);
            }
        }
        return dp1[ind-1][n];
    }

    private static int helperRodCuttingProblemTopDown(int[] a, int n, int ind, int[][] dp) {
        if(ind==0){
            return a[0] * n;
        }

        if(dp[ind][n] != 0){
            return dp[ind][n];
        }

        int notTake = helperRodCuttingProblemTopDown(a,n,ind-1,dp);
        int take = Integer.MIN_VALUE;
        int rodLength = ind+1;
        if(rodLength <= n){
            take = a[ind] + helperRodCuttingProblemTopDown(a,n-rodLength,ind,dp);
        }

        dp[ind][n] = Math.max(take,notTake);

        return dp[ind][n];
    }

    private static int helperRodCuttingProblem(int[] a, int n, int ind) {
        if(ind==0){
            return a[0] * n;
        }

        int notTake = helperRodCuttingProblem(a,n,ind-1);
        int take = Integer.MIN_VALUE;
        int rodLength = ind+1;
        if(rodLength <= n){
            take = a[ind] + helperRodCuttingProblem(a,n-rodLength,ind);
        }

        return Math.max(take,notTake);
    }
}
