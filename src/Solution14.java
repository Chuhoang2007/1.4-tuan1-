public class Solution14{
    public static long fibonacci(long n){
        if(n==1 || n==0){
            return n;
        }
        long fib1=1l;
        long fib2=0l;
        long fibn=0l;
        for(long i=2;i<=n;i++){
            fibn=fib1+fib2;
            fib2=fib1;
            fib1=fibn;
        }
        return fibn;

    }

}