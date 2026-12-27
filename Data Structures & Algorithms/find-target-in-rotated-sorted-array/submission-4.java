class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length;

        while(left < right)
        {
            int mid = (right - left) / 2 + left;
            int valueAtMid = nums[mid];

            if(valueAtMid == target)
            {
                return mid;
            }

            if(nums[left] < valueAtMid)
            {
                if(target < nums[left] || target > valueAtMid)
                {
                    left = mid + 1;
                }
                else {
                    right = mid;
                }
            }
            else
            {
                if(target > nums[right - 1] || target < valueAtMid)
                {
                    right = mid;
                }
                else {
                    left = mid + 1;
                }
            }
        }
        return -1;
    }
}
