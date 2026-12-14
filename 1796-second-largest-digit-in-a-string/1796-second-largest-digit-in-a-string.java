class Solution {
 public int secondHighest(String s) {
    int max = Integer.MIN_VALUE;
    int ans = Integer.MIN_VALUE;

    for (int i = 0; i < s.length(); i++) {
        char ch = s.charAt(i);
        if (Character.isDigit(ch)) {
            int digit = ch - '0';
            if (digit > max) {
                ans = max;
                max = digit;
            } else if (digit < max && digit > ans) {
                ans = digit;
            }
        }
    }

    return (ans == Integer.MIN_VALUE) ? -1 : ans;
}}
