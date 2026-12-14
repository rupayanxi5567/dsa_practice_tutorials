package dp_qns;

public class PrintLongestCommonSubsequence {
    public static void main(String[] args) {
        String s = "abaaa";
        String t = "baabaca";

        System.out.println(printLCS(s, t));
    }

    private static String printLCS(String s, String t) {
        int m = s.length();
        int n = t.length();

        int [][] dp = new int[m+1][n+1];

        for(int i=0;i<=m;i++){
            dp[i][0] = 0;
        }

        for(int j=0;j<=n;j++){
            dp[0][j] = 0;
        }

        for(int i=1;i<=m;i++){
            for(int j=1;j<=n;j++){
                if(s.charAt(i-1) == t.charAt(j-1)){
                    dp[i][j] = 1 + dp[i-1][j-1];
                }else{
                    dp[i][j] = Math.max(dp[i][j-1],dp[i-1][j]);
                }
            }
        }

        int len = dp[m][n];
        char[] ans = new char[len];
        int index = len-1;

        int i = m;
        int j = n;

        while (i>0 && j>0){
            if(s.charAt(i-1) == t.charAt(j-1)){
                ans[index] = s.charAt(i-1);
                index--;
                i--;
                j--;
            }else if(dp[i-1][j] > dp[i][j-1]){
                i--;
            }else{
                j--;
            }
        }
        return new String(ans);
    }
}
