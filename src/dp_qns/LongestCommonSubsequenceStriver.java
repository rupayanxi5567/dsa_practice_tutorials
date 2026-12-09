package dp_qns;

public class LongestCommonSubsequenceStriver {
    static void main(String[] args) {
        String s1 = "acd";
        String s2 = "ced";

        int n1 = s1.length();
        int n2 = s2.length();

        System.out.println(helperLongestCommonSubsequenceStriver(s1,s2,n1-1,n2-1));;

        int [][]dp = new int[n1][n2];
        System.out.println(helperLongestCommonSubsequenceStriverTopDown(s1,s2,n1-1,n2-1,dp));;

        int [][]dp1 = new int[n1+1][n2+1];
        System.out.println(helperLongestCommonSubsequenceStriverBottomUp(s1,s2,n1,n2,dp1));;
    }

    private static int helperLongestCommonSubsequenceStriverBottomUp(String s1, String s2, int n1, int n2, int[][] dp1) {
        for(int i=1;i<=n1;i++){
            for(int j=1;j<=n2;j++){
                char c1 = s1.charAt(i-1);
                char c2 = s2.charAt(j-1);

                if(c1==c2){
                    dp1[i][j] = 1 + dp1[i-1][j-1];
                }else{
                    dp1[i][j] = Math.max(dp1[i-1][j],dp1[i][j-1]);
                }
            }
        }
        return dp1[n1][n2];
    }

    private static int helperLongestCommonSubsequenceStriverTopDown(String s1, String s2, int n1, int n2, int[][] dp) {
        if(n1<0 || n2<0){
            return 0;
        }

        if(dp[n1][n2] != 0){
            return dp[n1][n2];
        }

        char c1 = s1.charAt(n1);
        char c2 = s2.charAt(n2);

        if(c1==c2){
            return dp[n1][n2] = 1 + helperLongestCommonSubsequenceStriverTopDown(s1,s2,n1-1,n2-1,dp);
        }

        return dp[n1][n2] = Math.max(helperLongestCommonSubsequenceStriverTopDown(s1,s2,n1-1,n2,dp), helperLongestCommonSubsequenceStriverTopDown(s1,s2,n1,n2-1,dp));

    }

    private static int helperLongestCommonSubsequenceStriver(String s1, String s2, int n1, int n2) {
        if(n1<0 || n2<0){
            return 0;
        }

        char c1 = s1.charAt(n1);
        char c2 = s2.charAt(n2);

        if(c1==c2){
            return 1 + helperLongestCommonSubsequenceStriver(s1,s2,n1-1,n2-1);
        }

        return Math.max(helperLongestCommonSubsequenceStriver(s1,s2,n1-1,n2), helperLongestCommonSubsequenceStriver(s1,s2,n1,n2-1));
    }
}
