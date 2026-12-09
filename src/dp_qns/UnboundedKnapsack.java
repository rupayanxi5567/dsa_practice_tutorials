package dp_qns;

public class UnboundedKnapsack {
    static void main(String[] args) {
        int []a = {5,11,13};
        int []wt = {2,4,6};

        int n = a.length;
        int cap = 10;

        System.out.println(helperUnboundedKnapsack(a,wt,n-1,cap));;

        int [][] dp = new int[n][cap+1];
        System.out.println(helperUnboundedKnapsackTopDown(a,wt,n-1,cap,dp));;

        int [][] dp1 = new int[n][cap+1];
        System.out.println(helperUnboundedKnapsackBottomUp(a,wt,n,cap,dp1));;
    }

    private static int helperUnboundedKnapsackBottomUp(int[] a, int[] wt, int n, int cap, int[][] dp1) {

        for(int c=0;c<=cap;c++){
            dp1[0][c] = (c / wt[0]) * a[0];
        }

        for(int i=1;i<n;i++){
            for(int c=0;c<=cap;c++){
                int notPick = dp1[i-1][c];
                int pick = 0;
                if(c - wt[i] >= 0){
                    pick = a[i] + dp1[i][c-wt[i]];
                }
                dp1[i][c] = Math.max(pick,notPick);
            }
        }
        return dp1[n-1][cap];
    }

    private static int helperUnboundedKnapsackTopDown(int[] a, int[] wt, int n, int cap, int[][] dp) {
        if(n==0){
            return (int) (cap / wt[0]) * a[0];
        }

        if(dp[n][cap] != 0){
            return dp[n][cap];
        }

        int notPick = helperUnboundedKnapsackTopDown(a,wt,n-1, cap,dp);
        int pick = 0;
        if(cap - wt[n] >= 0){
            pick = a[n] + helperUnboundedKnapsackTopDown(a,wt,n,cap-wt[n],dp);
        }

        dp[n][cap] = Math.max(pick,notPick);
        return dp[n][cap];
    }

    private static int helperUnboundedKnapsack(int[] a, int[] wt, int n, int cap) {
        if(n==0){
            return (int) (cap / wt[0]) * a[0];
        }

        int notPick = helperUnboundedKnapsack(a,wt,n-1, cap);
        int pick = 0;
        if(cap - wt[n] >= 0){
            pick = a[n] + helperUnboundedKnapsack(a,wt,n,cap-wt[n]);
        }

        return Math.max(pick,notPick);
    }
}
