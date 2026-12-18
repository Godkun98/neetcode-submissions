class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int first=0; int last= numbers.length-1;
     
        while(first < last){
            if (target == numbers[first]+ numbers[last]){
             return new int[]{first + 1, last + 1};
             }
            else{
                if (target<(numbers[first]+ numbers[last])){
                    last--;
                    }
                else{
                    first++;
                }
            }
        }return new int[] {0,0};
        
    
    }
}
