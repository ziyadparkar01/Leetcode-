class Solution {
    public int[] shuffle(int[] nums, int n) {
        int x=0;
   
        int a []= new int [2*n];
        for(int i=0;i<n;i++)
        {
            a[x++]=nums[i];
            a[x++]=nums[i+n];
        }
        return a;
    }
}
