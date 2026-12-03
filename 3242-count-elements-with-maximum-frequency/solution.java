class Solution {
    public int maxFrequencyElements(int[] nums) {
        Arrays.sort(nums);
        int count = 1, max = 1, total = 1;

        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                count++;
            } else {
                count = 1;
            }
            if (count > max) {
                max = count;
                total = count;
            } else if (count == max) {
                total += count;
            }
        }
        return total;
    }
}
