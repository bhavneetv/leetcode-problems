class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int maxLength = 0;

        int left = 0;
        int[] index = new int[15];

        for (int right = 0; right < n; right++) {
            char current = s.charAt(right);

            left = Math.max(left, index[current]);

            maxLength = Math.max(maxLength, right - left + 1);

            index[current] = right + 1;
        }

        return maxLength;
    }
}
