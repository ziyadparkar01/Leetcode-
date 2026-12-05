class Solution {
    public boolean digits(int x)
    {
        int num=x;
        while(x!=0)
        {
            int digit=x%10;
            if(digit==0 || num%digit!=0)
            return false;
            x=x/10;
        }
        return true;
    }
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> nums=new ArrayList<>();
        for(int i=left;i<=right;i++)
        {
            if(digits(i))
            {
                nums.add(i);
            }
        }
        return nums;
    }
}
