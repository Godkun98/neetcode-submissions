class Solution {
    public int trap(int[] heights){
        int n = heights.length;
        int left=0;int right=n-1;
        int water=0;
        int leftMAX=0;int rightMAX=0; 
        while (left < right) {

    if (heights[left] <= heights[right]) {

        if (heights[left] >= leftMAX) {
            leftMAX = heights[left];
        } else {
            water += leftMAX - heights[left];
        }

        left++;

    } else {

        if (heights[right] >= rightMAX) {
            rightMAX = heights[right];
        } else {
            water += rightMAX - heights[right];
        }

        right--;
    }
}
            return water;
        
           }}

        
        
    

