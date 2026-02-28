public class Solution18 {
    public boolean isPalindrome(int n){
        int res=0;
        int cur=n;
        while(n>0){
            res= res*10+n%10;
            n=n/10;
        }
        if(cur==res){
            return true;
        }
        return false;
    }
}
