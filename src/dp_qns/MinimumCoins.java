package dp_qns;

public class MinimumCoins {
    static void main(String[] args) {
        int []a = {1,2,3};
        int tar = 7;
        int n=a.length;

        System.out.println(helperMinimumCoins(a,tar,n-1));;

        int [][] dp = new int[n][tar+1];
        System.out.println(helperMinimumCoinsTopDown(a,tar,n-1,dp));;

        int [][] dp1 = new int[n][tar+1];
        System.out.println(helperMinimumCoinsBottomUp(a,tar,n,dp1));;
    }

    private static int helperMinimumCoinsBottomUp(int[] a, int tar, int n, int[][] dp1) {
        for(int t=0;t<=tar;t++){
            if(t % a[0] == 0){
                dp1[0][t] = t/a[0];
            }else{
                dp1[0][t] = (int) 1e9;
            }
        }

        for(int ind=1;ind<n;ind++){
            for(int t=0;t<=tar;t++){
                int notPick = dp1[ind-1][t];
                int pick = (int) 1e9;
                if(t-a[ind] >= 0){
                    pick = 1 + dp1[ind][t-a[ind]];
                }
                dp1[ind][t] = Math.min(pick,notPick);
            }
        }
        return dp1[n-1][tar];
    }

    private static int helperMinimumCoinsTopDown(int[] a, int tar, int n, int[][] dp) {
        if(n==0){
            if(tar % a[0] == 0){
                return tar / a[0];
            }
            return (int) 1e9;
        }

        if(dp[n][tar] != 0){
            return dp[n][tar];
        }

        int notPick = helperMinimumCoinsTopDown(a,tar,n-1,dp);
        int pick = (int) 1e9;
        if(tar-a[n] >= 0){
            pick = 1 + helperMinimumCoinsTopDown(a,tar-a[n],n,dp);
        }
        dp[n][tar] = Math.min(pick,notPick);
        return dp[n][tar];
    }

    private static int helperMinimumCoins(int[] a, int tar, int n) {
        if(n==0){
            if(tar % a[0] == 0){
                return tar / a[0];
            }
            return (int) 1e9;
        }

        int notPick = helperMinimumCoins(a,tar,n-1);
        int pick = (int) 1e9;
        if(tar-a[n] >= 0){
            pick = 1 + helperMinimumCoins(a,tar-a[n],n);
        }

        return Math.min(pick,notPick);
    }
}
