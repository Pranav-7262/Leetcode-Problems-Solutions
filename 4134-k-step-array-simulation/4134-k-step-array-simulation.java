class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;
        int[] copy = Arrays.copyOf(nums, n);

        while (k > 0) {
            for (int i = 0; i < n; i++) {
                 if (i > 0) {
                    if (nums[i] > nums[i - 1]) {
                        copy[i] += 1;
                    }
                }
                if (i < n - 1) {

                    if (nums[i] <= nums[i + 1]) {
                        copy[i] -= 1;
                    }
                }
               

            }
            k--;
             for (int i = 0; i < n; i++) {
                nums[i] = copy[i];
            }
        }
        return copy;
    }
}