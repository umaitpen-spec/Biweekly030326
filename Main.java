public class Main {
    static void main() {
        int[] arr = {7,1,5,3,6,4};
        System.out.println(maxProfit(arr));
    }
    public static int maxProfit(int[] arr)
    {
        int ans = 0,n = arr.length;
        for(int i=1;i<n;i++)
            if(arr[i-1] < arr[i])
                ans += arr[i] - arr[i-1];
        return ans;
    }
}
