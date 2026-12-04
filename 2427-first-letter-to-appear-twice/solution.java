class Solution {
    public char repeatedCharacter(String s) {
        char ch = '%';
        int minindex = s.length();

        for (int i = 0; i < s.length(); i++) {
            int count = 1;
            for (int j = i + 1; j < s.length(); j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    count++;
                    if (count == 2 && j < minindex) {
                        minindex = j;
                        ch = s.charAt(i);
                    }
                    break;
                }
            }
        }
        return ch;
    }
}
