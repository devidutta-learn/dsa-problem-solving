class Solution {
    public boolean containsDuplicate(int[] nums) {
        // Pre-size using load factor 0.75 to avoid internal resizing
        Set<Integer> seen = new HashSet<>((int) (nums.length / 0.75) + 1);

        for (int num : nums) {
            // add() returns false if 'num' is already present in the set
            if (!seen.add(num)) {
                return true;
            }
        }
        return false;
        /*
        Sorting (When Extra Space Is Restricted)
        Time Complexity: O(n log n)
        Space Complexity: O(log n)

        Arrays.sort(nums);
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) {
                return true;
            }
        }
        return false;
        */
    }
}