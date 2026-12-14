package dp_qns;

public class MinimumInsertionsToMakeStringPalindrome {
    static void main(String[] args) {
        String s1 = "codingninja";
        int n1 = s1.length();

        int res = n1-lps(s1,n1);

        System.out.println(res);
    }

    private static int lps(String s1, int n1) {
        StringBuilder sb = new StringBuilder(s1);
        String s2 = sb.reverse().toString();

        int n2 = s1.length();

        int [][] dp1 = new int[n1+1][n2+1];

        return helperLongestPalindromicSubsequenceBottomUp(s1,s2,n1,n2,dp1);
    }

    private static int helperLongestPalindromicSubsequenceBottomUp(String s1, String s2, int n1, int n2, int[][] dp1) {
        for(int i=1;i<=n1;i++){
            for(int j=1;j<=n2;j++){
                char c1 = s1.charAt(i-1);
                char c2 = s2.charAt(j-1);

                if(c1==c2){
                    dp1[i][j] = 1+dp1[i-1][j-1];
                }else{
                    dp1[i][j] = Math.max(dp1[i][j-1],dp1[i-1][j]);
                }
            }
        }
        return dp1[n1][n2];
    }
}
