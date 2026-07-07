class Solution {
    public boolean isAnagram(String s, String t) {

        char[] sChars = s.toCharArray();
        char[] tChars = t.toCharArray();

        Arrays.sort(sChars);
        Arrays.sort(tChars);

        String orderS = new String(sChars);
        String orderT = new String(tChars);

        if (orderS.equals(orderT)) {
            return true;
        }

        return false;

    }
}
