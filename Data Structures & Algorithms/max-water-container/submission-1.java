class Solution {
    public int maxArea(int[] heights) {
        int biggestArea = 0;

        int left = 0;
        int right = heights.length - 1;

        while(left < right)
        {
            int area = Math.min(heights[right], heights[left]) * (right - left);
            biggestArea = Math.max(area,biggestArea);

            if(heights[left] < heights[right])
            {
                left++;
            }
            else {
                right--;
            }
        }

        return biggestArea;
    }
}
