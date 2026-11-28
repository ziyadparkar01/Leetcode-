class Solution {
    public int findNonMinOrMax(int[] nums) {
        Arrays.sort(nums);
        int min=nums[0];
        int max=nums[nums.length-1];
     int x=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]!=min && nums[i]!=max)
            {
                x=nums[i];
                return x;
            }
        }
return -1;
       
    }
}
