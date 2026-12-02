package dp_qns;

public class KnapSack {
    static void main(String[] args) {
        int []a={30,40,60};
        int[] wt = {3, 2, 4};
        int n = a.length;
        int cap=6;

        System.out.println(helperKnappSack(wt,a,n-1,cap));;

        int [][]dp = new int[n][cap+1];
        System.out.println(helperKnappSackTopDown(wt,a,n-1,cap,dp));;

        int [][]dp1 = new int[n][cap+1];
        System.out.println(helperKnappSackBottomUp(wt,a,n,cap,dp1));;
    }

    private static int helperKnappSackBottomUp(int[] wt, int[] a, int n, int cap, int[][] dp1) {
        for (int w = 0; w <= cap; w++) {
            dp1[0][w] = (wt[0] <= w) ? a[0] : 0;
        }

        for(int ind=1;ind<n;ind++){
            for(int w=0;w<=cap;w++){
                int notPick = dp1[ind-1][w];

                int pick = 0;
                if(wt[ind] <= w){
                    pick = a[ind] + dp1[ind-1][w-wt[ind]];
                }
                dp1[ind][w] = Math.max(pick,notPick);
            }
        }
        return dp1[n-1][cap];
    }

    private static int helperKnappSackTopDown(int[] wt, int[] a, int n, int cap, int[][] dp) {
        if(cap==0){
            return 0;
        }
        if(n==0){
            return wt[0] <= cap ? a[0] : 0;
        }

        if(dp[n][cap] != 0){
            return dp[n][cap];
        }

        int notPick = helperKnappSackTopDown(wt,a, n-1,cap,dp);

        int pick = 0;
        if(wt[n] <= cap){
            pick = a[n] + helperKnappSackTopDown(wt,a, n-1,cap-wt[n],dp);
        }
        dp[n][cap] = Math.max(pick,notPick);
        return dp[n][cap];
    }

    private static int helperKnappSack(int[] wt, int[] a, int n, int cap) {
        if(cap==0){
            return 0;
        }
        if(n==0){
            return wt[0] <= cap ? a[0] : 0;
        }
        int notPick = helperKnappSack(wt,a, n-1,cap);
        int pick = 0;
        if(wt[n] <= cap){
            pick = a[n] + helperKnappSack(wt,a, n-1,cap-wt[n]);
        }

        return Math.max(pick,notPick);
    }
}
