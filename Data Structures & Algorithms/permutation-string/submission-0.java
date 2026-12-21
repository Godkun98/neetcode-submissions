class Solution {
    public boolean checkInclusion(String s1, String s2) {
      if (s1.length()>s2.length()){return false;};
      int[] freq1= new int[26]; int[] freq2= new int[26]; 
      for (int i = 0; i < s1.length(); i++) {
            int index = s1.charAt(i) - 'a';
            freq1[index]++;
        }
      for (int i =0;i<s1.length();i++){
        int index = s2.charAt(i) - 'a';
        freq2[index]++;
      }
      if(Arrays.equals(freq1,freq2)){
        return true;
      }
      int left =0;
      int right=s1.length();
      while(right<s2.length()){
         int leftIndex = s2.charAt(left) - 'a';freq2[leftIndex]--;
         int rightIndex = s2.charAt(right) - 'a';freq2[rightIndex]++;
         left++;right++;
         if(Arrays.equals(freq1,freq2)){
        return true;
      }
      }return false;
    
    }
}
