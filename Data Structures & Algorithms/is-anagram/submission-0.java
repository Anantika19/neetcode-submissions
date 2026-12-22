class Solution {
    public boolean isAnagram(String s, String t) {
         if(s.length() != t.length()){
            return false;
        }
        HashMap<Character, Integer> wow = new HashMap<>();
        for(int i = 0; i<s.length(); i++){
            wow.put(s.charAt(i), wow.getOrDefault(s.charAt(i), 0) + 1);
        }
        for(int i = 0; i<t.length(); i++){
           
           char ch = t.charAt(i);if (!wow.containsKey(ch) || wow.get(ch) == 0) {
    return false;
}
           wow.put(ch, wow.get(ch) - 1);


        }
        return true;
    }
}
