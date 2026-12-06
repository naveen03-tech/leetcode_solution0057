import java.util.HashSet;
class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
    int l = 0;
        HashSet <Integer> p = new HashSet<>();
        int r = 0;
        long sum = 0;
        long maxp = 0;
        while(r < nums.length){
           while(p.contains(nums[r])){
            sum -= nums[l];
            p.remove(nums[l]);
            l++;
           }
           sum += nums[r];
           p.add(nums[r]);
           if( r -l +1 > k){
            sum -= nums[l];
            p.remove(nums[l]);
            l++;
           } 

           if(r - l + 1 == k){
            maxp= Math.max(maxp , sum);
           }
           r++;
        }
        return maxp;
    }
}