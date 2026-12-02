class Solution {
    public int maxFreqSum(String s) {
        int c = 0;
        int v = 0;
        for (int i = 0; i < s.length(); i++) {
            int count = 0;
            char ch = s.charAt(i);
            boolean isVowel = (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u');

            for (int j = i; j < s.length(); j++) {
                if (s.charAt(j) == ch) {
                    count++;
                }
            }

            if (isVowel) {
                v = Math.max(v, count);
            } else {
                c = Math.max(c, count);
            }
        }
        return c + v;
    }
}

