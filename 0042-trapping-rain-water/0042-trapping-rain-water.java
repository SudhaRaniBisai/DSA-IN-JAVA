class Solution {
    public int trap(int[] nums) {
        int l=0;
        int r=nums.length-1;
        int lmax=0;
        int rmax=0;
        int water=0;
        while(l<r)
        {     
           
            lmax=Math.max(lmax,nums[l]);
             rmax=Math.max(rmax,nums[r]);
            if(lmax<rmax)
            {
                water=water+lmax-nums[l];
                l++;
            }
            else
            {
                water=water+rmax-nums[r];
                r--;
            }
     
        }
        return water;
    }
}