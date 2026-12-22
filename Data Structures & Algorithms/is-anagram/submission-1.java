class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() !=t.length()) return false;

        char[] stoArray=s.toCharArray();
        char[] ttoArray=t.toCharArray();
        Arrays.sort(stoArray);
        Arrays.sort(ttoArray);

        return Arrays.equals(stoArray,ttoArray);
    }
}
