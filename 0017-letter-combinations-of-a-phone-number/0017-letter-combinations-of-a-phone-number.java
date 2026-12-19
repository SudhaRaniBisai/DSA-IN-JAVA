class Solution {
    public static void fun(String digits,HashMap<Character, String> map,List<String> ans,String s,int i)
    {
        if(i==digits.length())
        { ans.add(s);
          return; 
        }
        char d = digits.charAt(i);
        String temp=map.get(d);
        for(int j=0;j<temp.length();j++)
        {
            fun(digits,map,ans,s+temp.charAt(j),i+1);
        }
    }
    public List<String> letterCombinations(String digits) {
     HashMap<Character, String> map = new HashMap<>();
     map.put('2', "abc");
     map.put('3', "def");
     map.put('4', "ghi");
     map.put('5', "jkl");
     map.put('6', "mno");
     map.put('7', "pqrs");
     map.put('8', "tuv");
     map.put('9', "wxyz");
     List<String> ans = new ArrayList<>();
     fun(digits,map,ans,"",0);
     return ans;

    }
}