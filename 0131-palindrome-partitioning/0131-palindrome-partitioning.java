class Solution {
    public static void fun(List<List<String>> ans ,List<String> l,int index,String s)
    {
        if(index==s.length())
        {
            ans.add(new ArrayList<>(l));
            return;
        }
        for(int i=index;i<s.length();i++)
        {
            if(isPalindrome(s,index,i))
            {
                l.add(s.substring(index,i+1));
                fun(ans,l,i+1,s);
                l.remove(l.size()-1);
            }
        }
    }
    public static boolean isPalindrome(String s,int i,int j)
    {
        while(i<=j)
        {
            if(s.charAt(i)!=s.charAt(j))
            {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        List<String> l= new ArrayList<>();
        fun(ans,l,0,s);
        return ans;
    }
}