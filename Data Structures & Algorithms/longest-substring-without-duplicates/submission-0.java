class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left=0;  int right=0;
        int maxlength=0;
        HashSet<Character> set = new HashSet<>();
        while(right<s.length()){
            char current=s.charAt(right);
            if(set.contains(current)){
                set.remove(s.charAt(left));
                left++;
                }
            else{
                set.add(current);
                int hehe=right-left+1;
                maxlength=Math.max(maxlength,hehe);
                right++;
            }
        }
return maxlength;
    }
}
