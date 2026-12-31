class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int l=0;
        long window=0;
        long sum=0;
        for(int r=0;r<nums.length;r++)
        {   
            window=window+nums[r];
            map.put(nums[r],map.getOrDefault(nums[r],0)+1);
            if(r-l+1>k)
            {
                window=window-nums[l];
                map.put(nums[l],map.getOrDefault(nums[l],0)-1);
                if(map.get(nums[l])==0)
                {
                    map.remove(nums[l]);
                }
                l++;
            }
            if(map.size()==k && r-l+1==k)
            {
                sum=Math.max(sum,window);
            }
        }

        return sum;
    }
}