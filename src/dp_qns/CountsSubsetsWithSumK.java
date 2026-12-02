package dp_qns;

public class CountsSubsetsWithSumK {
    static void main(String[] args) {
        int []a = {1,2,3,2};
        int x = 3;
        int n=a.length;

        System.out.println(helperCountsSubsetsWithSumK(n-1,a,x));;

        int [][]dp=new int[n][x+1];
        System.out.println(helperCountsSubsetsWithSumKTopDown(n-1,a,x,dp));;

        int [][]dp1=new int[n][x+1];
        System.out.println(helperCountsSubsetsWithSumKBottomUp(n-1,a,x,dp1));;
    }

    private static int helperCountsSubsetsWithSumKBottomUp(int ind, int[] a, int x, int[][] dp1) {
        int n=a.length;
        for(int i=0;i<n;i++){
            dp1[i][0]=1;
        }
        if(a[0] <= x){
            dp1[0][a[0]]=1;
        }

        for(int i=1;i<n;i++){
            for(int s=0;s<=x;s++){
                int notPick = dp1[i-1][s];
                int pick=0;
                if(a[i]<=s){
                    pick = dp1[i-1][s-a[i]];
                }
                dp1[i][s] = notPick+pick;
            }
        }
        return dp1[n-1][x];
    }

    private static int helperCountsSubsetsWithSumKTopDown(int i, int[] a, int x, int[][] dp) {
        if(x==0){
            return 1;
        }

        if(i==0){
            return x==a[i] ? 1 : 0;
        }

        if(dp[i][x] != 0){
            return dp[i][x];
        }

        int notPick = helperCountsSubsetsWithSumKTopDown(i-1,a,x,dp);
        int pick=0;
        if(a[i]<=x){
            pick = helperCountsSubsetsWithSumKTopDown(i-1,a,x-a[i],dp);
        }

        return dp[i][x] = notPick+pick;
    }

    private static int helperCountsSubsetsWithSumK(int i, int[] a, int x) {
        if(x==0){
            return 1;
        }

        if(i==0){
            if(x==a[i]){
                return 1;
            }
            return 0;
        }

        int notPick = helperCountsSubsetsWithSumK(i-1,a,x);
        int pick = 0;
        if(a[i]<=x){
            pick = helperCountsSubsetsWithSumK(i-1,a,x-a[i]);
        }

        return pick+notPick;
    }
}
