public class Solution {

// Sort the array
// [2, 3, 4, 4, 5, 10, 20]

// Remove duplicates
// [2, 3, 4, 5, 10, 20]

// Find the difference between adjacent elements

// If difference == 1, increment current length

// Otherwise, reset current length to 1

// Keep track of maximum length

    public int longestConsecutive(int[] nums) {

        if (nums.length == 0) {
            return 0;
        }

        Arrays.sort(nums);

        int longest = 1;
        int length = 1;

        for (int i = 1; i < nums.length; i++) {

            // Skip duplicates
            if (nums[i] == nums[i - 1]) {
                continue;
            }

            // Check if consecutive
            if (nums[i] - nums[i - 1] == 1) {
                length++;
            } else {
                length = 1;
            }

            longest = Math.max(longest, length);
        }

        return longest;
    }
}