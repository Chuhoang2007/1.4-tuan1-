public class Solution19 {
    public int sumOfDigits(int n){
        int res=0;
        while(n>0){
            res=res+n%10;
            n=n/10;
        }
        return res;
    }
}
