class Solution {
    private static final int NOT_FOUND = -1;

    public int search(int[] nums, int target) {
        if (nums.length == 0) {
            return NOT_FOUND;
        }

        if (nums.length == 1) {
            return nums[0] == target ? 0 : NOT_FOUND;
        }

        if (nums[0] > target || nums[nums.length - 1] < target) {
            return NOT_FOUND;
        }
        
        int midPointIdx = -1;
        int leftIdx = 0;
        int rightIdx = nums.length-1;
        do {
            if(leftIdx == rightIdx) {
                return nums[leftIdx] == target ? leftIdx : NOT_FOUND;
            }

            midPointIdx = (leftIdx + rightIdx) / 2;

            if (nums[midPointIdx] == target) {
                return midPointIdx;
            } else if(nums[midPointIdx] < target) {
                leftIdx = midPointIdx + 1;
            } else {
                rightIdx = midPointIdx - 1;
            }
        } while (rightIdx - leftIdx > -1);

        return NOT_FOUND;
    }
}
