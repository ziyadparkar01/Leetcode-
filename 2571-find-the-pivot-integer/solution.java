class Solution {
    public int pivotInteger(int n) {
        int sum=0;
     
        for(int i=1;i<=n;i++)
        {
            sum+=i;
            int piv=0;
            for(int x=i;x<=n;x++)
            {
                piv+=x;
               
            }
             if(sum==piv)
                return i;
        }
        return -1;
    }
}
