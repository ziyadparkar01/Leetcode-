class Solution {
    public int[] findErrorNums(int[] nums) {
        int repeated=0, missing=0, n = nums.length;

        int[] map = new int[n + 1];

        for(int i = 0; i < n; i++){
            map[nums[i]]++;
        }

        for(int i = 1; i < n + 1; i++){
            if(map[i] == 0) missing = i;
            else if(map[i] == 2) repeated = i; 
        }

        return new int[]{repeated, missing};        
    }
}
