class Solution {
    public int canBeTypedWords(String text, String brokenLetters) {
        int count = 0;
        boolean isbroken = false;

        for (int i = 0; i < text.length(); i++) {

            for (int j = 0; j < brokenLetters.length(); j++) {
                if (text.charAt(i) == brokenLetters.charAt(j)) {
                    isbroken = true;
                    break;
                }
            }

            if (text.charAt(i) == ' ') {
                if (isbroken == false) {
                    count++;
                }
                isbroken = false;
            }
        }

        if (isbroken == false) {
            count++;
        }

        return count;
    }
}

