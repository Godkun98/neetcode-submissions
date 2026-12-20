class Solution {
    public int characterReplacement(String s, int k) {
        int left=0;int maxfreq=0;int maxlength=0;
 
        int[] freq = new int[26];
        for(int right=0;right<s.length();right++){
            int index = s.charAt(right) - 'A';
            freq[index]++;
            maxfreq=Math.max(freq[index],maxfreq);
            int window=(right-left+1);
            if (window-maxfreq>k){
                int leftIndex = s.charAt(left) - 'A';
                 freq[leftIndex]--; left++;
            }maxlength = Math.max(maxlength, right - left + 1);



        }return maxlength;


    }
}
