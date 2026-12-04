class Solution {
    public int majorityElement(int[] nums) {
        int ans = nums[0];
        int cnt = 1;

        for(int i =1; i < nums.length; i++){
            if(ans == nums[i]) cnt++;
            else cnt--;
            
            if(cnt < 0){
                ans = nums[i];
                cnt = 1;
            }
        }
        return ans;
    }
}  

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna