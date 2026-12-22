class Solution {
    public String minWindow(String s, String t) {

        // Step 1: Edge case
        if (t.length() > s.length()) {
            return "";
        }

        // Step 2: Frequency maps
        HashMap<Character, Integer> required = new HashMap<>();
        HashMap<Character, Integer> window = new HashMap<>();

        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            required.put(c, required.getOrDefault(c, 0) + 1);
        }

        // Step 3: Initialize variables
        int left = 0;
        int right = 0;

        int formed = 0;
        int requiredCount = required.size();

        int minLength = Integer.MAX_VALUE;
        int minStart = 0;

        // Step 4: Expand window
        while (right < s.length()) {

            char c = s.charAt(right);
            window.put(c, window.getOrDefault(c, 0) + 1);

            if (required.containsKey(c) &&
                window.get(c).intValue() == required.get(c).intValue()) {
                formed++;
            }

            right++;

            // Step 5: Check validity
            while (formed == requiredCount) {

                // Step 6: Record minimum
                int currentLength = right - left;

                if (currentLength < minLength) {
                    minLength = currentLength;
                    minStart = left;
                }

                // Step 7: Shrink window
                char leftChar = s.charAt(left);
                window.put(leftChar, window.get(leftChar) - 1);

                if (required.containsKey(leftChar) &&
                    window.get(leftChar) < required.get(leftChar)) {
                    formed--;
                }

                left++;
            }
        }

        // Step 8: Loop completes

        // Step 9: Return answer
        if (minLength == Integer.MAX_VALUE) {
            return "";
        }

        return s.substring(minStart, minStart + minLength);
    }
}