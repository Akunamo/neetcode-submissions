class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();

        Arrays.sort(nums);
        for(int i = 0;i < nums.length; ++i)
        {
            if(nums[i] > 0)
            {
                break;
            }
            if(i > 0 && nums[i] == nums[i - 1])
            {
                continue;
            }

            int left = i + 1;
            int right = nums.length - 1;

            while(left < right)
            {
                int sum = nums[i] + nums[left] + nums[right];
                if(sum > 0)
                {
                    right--;
                } else if (sum < 0)
                {
                    left++;
                } else 
                {
                    List<Integer> l = new ArrayList<>();

                    l.add(nums[i]);
                    l.add(nums[left]);
                    l.add(nums[right]);
                    list.add(l);

                    left++;
                    while(left < right && nums[left] == nums[left - 1])
                    {
                        left++;
                    }
                }
            }
        }
        return list;
    }
}
