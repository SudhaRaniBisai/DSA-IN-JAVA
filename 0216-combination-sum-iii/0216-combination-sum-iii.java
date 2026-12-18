class Solution{
public static void fun(int i,int k,int sum ,int n,List<Integer> l,List<List<Integer>> ans)
{
      
        if(k==0)
        {
            if(sum==n)
            {
                ans.add(new ArrayList<>(l));
            }
            return;
        }
     if(k<0 ||i>9)
      {
        return;
      }
        l.add(i);
        fun(i+1,k-1,sum+i,n,l,ans);
        l.remove(l.size()-1);
        fun(i+1,k,sum,n,l,ans);

      }
    public List<List<Integer>> combinationSum3(int k, int n) {
      List<List<Integer>> ans = new ArrayList<>();
      List<Integer> l= new ArrayList<>();
      fun(1,k,0,n,l,ans);
      return  ans;
        
    }
}