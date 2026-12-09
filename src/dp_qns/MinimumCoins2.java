package dp_qns;

public class MinimumCoins2 {
    static void main(String[] args) {
        int []a = {1,2,3};
        int tar = 7;
        int n=a.length;

        System.out.println(helperMinimumCoins(a,tar,n-1));;

        int [][] dp = new int[n][tar+1];
        System.out.println(helperrMinimumCoinsTopDown(a,tar,n-1,dp));;

        int [][] dp1 = new int[n][tar+1];
        System.out.println(helperrMinimumCoinsBottomUp(a,tar,n,dp1));;
    }

    private static int helperrMinimumCoinsBottomUp(int[] a, int tar, int n, int[][] dp1) {
        for(int t=0;t<=tar;t++){
            if(t % a[0] == 0){
                dp1[0][t] = 1;
            }else {
                dp1[0][t] = 0;
            }
        }

        for(int ind=1;ind<n;ind++){
            for(int t=0;t<=tar;t++){
                int notPick = dp1[ind-1][t];
                int pick = 0;
                if(t - a[ind] >= 0){
                    pick = dp1[ind][t-a[ind]];
                }

                dp1[ind][t] = pick+notPick;
            }
        }
        return dp1[n-1][tar];

    }

    private static int helperrMinimumCoinsTopDown(int[] a, int tar, int n, int[][] dp) {
        if(n==0){
            return tar % a[0] == 0 ? 1 : 0;
        }

        if(dp[n][tar] != 0){
            return dp[n][tar];
        }

        int notPick = helperrMinimumCoinsTopDown(a,tar,n-1,dp);
        int pick = 0;
        if(tar - a[n] >= 0){
            pick = helperrMinimumCoinsTopDown(a,tar-a[n],n,dp);
        }

        dp[n][tar] = pick+notPick;

        return dp[n][tar];
    }

    private static int helperMinimumCoins(int[] a, int tar, int n) {
        if(n==0){
            return tar % a[0] == 0 ? 1 : 0;
        }

        int notPick = helperMinimumCoins(a,tar,n-1);
        int pick = 0;
        if(tar-a[n] >= 0){
            pick = helperMinimumCoins(a,tar-a[n],n);
        }

        return pick+notPick;
    }

}


