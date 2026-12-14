class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        int[] alphabet1 = new int[26];
        for (char ch: s.toCharArray()) {
            int index = ch - 'a';
            alphabet1[index] = alphabet1[index] + 1;
        }
        int[] alphabet2 = new int[26];
        for (char ch: t.toCharArray()) {
            int index = ch - 'a';
            alphabet2[index] = alphabet2[index] + 1;
        }
        for (int i = 0; i< 26 ; i++) {
            if (alphabet1[i] != alphabet2[i]) return false;
        }
        return true;
    }
}
