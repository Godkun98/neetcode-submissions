
class Solution {
    public boolean hasDuplicate(int[] nums) {
        Arrays.sort(nums);
        int rox[]=nums;
        int key;
        for (int i=0; i<rox.length-1;i++){
            if (rox[i]==rox[i+1]){
                return true;
            }

        }
        return false;
    }
}