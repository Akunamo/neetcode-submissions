class Solution {
    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length;
        int small = Integer.MAX_VALUE;

        while(left < right)
        {
            int mid = left + ((right - left) / 2);

            if(nums[mid] < small)
            {
                small = nums[mid];
            }

            if(nums[mid] > nums[right - 1])
            {
                left = mid + 1;
            }
            else 
            {
                right = mid;
            }
        }

        return small;
    }
}
