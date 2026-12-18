class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> numd = new HashSet<>();
     
        for (int num : nums) {
               numd.add(num);
         }
         int longest=0;
         for (int num : numd) {
         if ( ! numd.contains(num - 1)) {
          int current = num;
          int count = 1;
           while  (numd.contains(current + 1)) {
                    current++;
                   count++;
        } longest = Math.max(longest, count);} 
}
     return longest ;   
    }
}
