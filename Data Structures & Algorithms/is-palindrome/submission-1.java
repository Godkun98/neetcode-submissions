class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();char[] arr = s.toCharArray();
        int  first=0; int  last= arr.length-1;
        while(first <= last){
              while (first < last && !Character.isLetterOrDigit(arr[first])) {
                first++;
            }

            while (first < last && !Character.isLetterOrDigit(arr[last])) {
                last--;
            }

            if(arr[first]==arr[last]){
                first++;
                last--;
                }
            else{
                return false;
            }
       
    } return true;
}
}