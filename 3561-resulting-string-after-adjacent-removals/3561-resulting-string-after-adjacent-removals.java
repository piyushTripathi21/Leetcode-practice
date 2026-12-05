class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();

        for (char ch : s.toCharArray()) {
            int n = st.length();

            if (n > 0 && isAdjacent(st.charAt(n - 1), ch)) {
                st.deleteCharAt(n - 1);
            } else {
                st.append(ch);
            }
        }

        return st.toString();
    }

    private boolean isAdjacent(char a, char b) {
        return Math.abs(a - b) == 1 || Math.abs(a - b) == 25;
    }
}