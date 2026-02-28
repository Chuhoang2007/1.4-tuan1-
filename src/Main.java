import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Solution14 so14= new Solution14();
        System.out.println(so14.fibonacci(4));
        Solution15 so15= new Solution15();
        System.out.println(so15.gcd(6,4));
        Solution16 so16= new Solution16();
        int n= sc.nextInt();
        for(int i =0;i<=n;i++){
            System.out.println(so16.isPrime(i));
        }
        Solution17 so17= new Solution17();
        System.out.println(so17.reverse(123));
        Solution18 so18=new Solution18();
        System.out.println(so18.isPalindrome(121));
        Solution19 so19= new Solution19();
        int a=sc.nextInt();
        System.out.println(so19.sumOfDigits(a));
        Solution110 so110= new Solution110();
        int[] x = {1,2,3,4,5,5,5,5,5,5};
        System.out.println(so110.secondLargest(x));
    }
}
