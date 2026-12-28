class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int n) {
        int ans=0;
        int temp=n;
        while(temp!=0)
        {
            ans=ans+(temp%10);
            temp=temp/10;
        }
        if(n%ans==0)
        {
            return ans;
        }
        return -1;
    }
}