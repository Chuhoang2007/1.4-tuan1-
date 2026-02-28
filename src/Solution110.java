public class Solution110 {
    public int secondLargest(int... arr){
        int res=0;
        int len=arr.length;
        for(int i=0;i<len;i++) {
            res=Math.max(res,arr[i]);
        }
        for(int i=0;i<len;i++) {
            if (arr[i] == res) {
                arr[i] = 0;
            }
        }
        res=0;
        for(int i=0;i<len;i++) {
            res=Math.max(res,arr[i]);
        }
        return res;
    }
}
