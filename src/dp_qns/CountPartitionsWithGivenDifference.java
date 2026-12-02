package dp_qns;

public class CountPartitionsWithGivenDifference {
    static void main(String[] args) {
        int []a = {6,4,5,2};
        int n=a.length;
        int d = 3;

        System.out.println(helperCountPartitionsWithGivenDifference(a,d,n));;
    }

    private static int helperCountPartitionsWithGivenDifference(int[] a, int d, int n) {
        int totSum=0;
        for(int x:a){
            totSum += x;
        }
        if(totSum-d % 2 ==1 || totSum-d < 0){
            return 0;
        }
        return helperCountsSubsetsWithSumK(n-1,a,(totSum-d) / 2);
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
