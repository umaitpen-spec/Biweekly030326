public class Main {
    static void main() {
        int[] arr = {7,1,5,3,6,4};
        System.out.println(maxProfit(arr));
    }
    public int sumC(int[] nums, int target) {
        Arrays.sort(nums);
        int ans  = nums[0] + nums[1] + nums[2], n = nums.length;
        for(int i=0;i<n-2;i++)
        {
            int left = i+1, right = n-1;
            while(left < right)
            {
                int sum = nums[i] + nums[left] + nums[right];
                if(Math.abs(sum-target) < Math.abs(ans - target))
                    ans = sum;
                if(sum < target)
                    left++;
                else if(sum > target)
                    right--;
                else
                    return sum;            
            }
        }
        return ans;
    }
    
     public int maxVal(int[] prices) {
        int min = prices[0], ans = 0,n = prices.length;
        for(int i=0;i<n;i++)
        {
            min = Math.min(min,prices[i]);
            ans = Math.max(ans,prices[i]-min);
        }
        return ans;
    }
    
   public int numOfWays(String s) {
        if(s.charAt(0) == '0') return 0;
        int n = s.length();
        int[] dp = new int[n+1];
        dp[0] = 1;
        dp[1] = 1;
        for(int i=2;i<=n;i++)
        {
            if(s.charAt(i-1)-'0' != 0)
                dp[i] += dp[i-1];
            if((s.charAt(i-2) == '1') || (s.charAt(i-2) == '2' &&
                s.charAt(i-1)-'0' < 7))
                dp[i] += dp[i-2];
        }
        return dp[n];
    }
}
