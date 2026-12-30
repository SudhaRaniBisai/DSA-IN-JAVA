class Solution {
    public int maxArea(int[] nums) {
        int i=0;
        int j=nums.length-1;
        int best=Integer.MIN_VALUE;
        while(i<j)
        {
           int max=Math.min(nums[i],nums[j]);
           best=Math.max(best,max*(j-i));
           if(nums[i]<=nums[j])
           {
            i++;
           }
           else
           {
            j--;
           }
        }
        return best;
    }
}