class Solution {
    public int trap(int[] nums) {
        int l=0;
        int r=nums.length-1;
        int lmax=0;
        int rmax=0;
        int water=0;
        while(l<r)
        {
            if(nums[l]<nums[r])
            {
                lmax=Math.max(lmax,nums[l]);
                water=water+lmax-nums[l];
                l++;
            }
            else
            {
                rmax=Math.max(rmax,nums[r]);
                water=water+rmax-nums[r];
                r--;
            }
     
        }
        return water;
    }
}