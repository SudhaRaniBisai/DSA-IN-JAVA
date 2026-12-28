class Solution {
    public boolean isPalindrome(int x) {
        int temp=x;
        if(x<0)
        {
            return false;
        }
        long ans=0;
        while(x!=0)
        {
            int rem=x%10;
            ans=ans*10+rem;
            x=x/10;
        }
        if((int)ans==temp)
        {
            return true;
        }
        return false;
    }
}