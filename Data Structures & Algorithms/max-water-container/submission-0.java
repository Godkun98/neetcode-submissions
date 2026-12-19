class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length;
        int left=0; int right=n-1;
        int area=0;
        int maxarea=0;
        while(left<right){
            int width =right-left;
            int smallerheight=Math.min(heights[left],heights[right]);
            area= width*smallerheight;
            maxarea=Math.max(maxarea,area);
            if (heights[left]<heights[right]){
                left++;
            }
            else{
                right--;
            }
            
            }return maxarea;


        }
        }
        

