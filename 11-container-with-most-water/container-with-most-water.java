class Solution {
    public int maxArea(int[] height) {
        int left = 0, right = height.length - 1;
        int water = 0, maxWater = 0;
        while(left < right)
        {
            water = (right - left)*Math.min(height[left],height[right]);
            if(maxWater < water)
            {
                maxWater = water;
            }
            if(height[left] < height[right])
            {
                left++;
            }
            else {
                right --;
            }
        }
        return maxWater;
    }
}