class Solution {
    public static void fun(int i,List<List<Integer>> ans,List<Integer> l,int[] nums)
    {
        ans.add( new ArrayList<>(l));
       for(int j=i;j<nums.length;j++)
       {
        if(j>i && nums[j]==nums[j-1])
        {
            continue;
        }
        l.add(nums[j]);
        fun(j+1,ans,l,nums);
        l.remove(l.size()-1);
        
       }
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
         Arrays.sort(nums);
        List<Integer> l = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        fun(0,ans,l,nums);
        return ans;
        
    }
}