class Solution {
    public boolean isAnagram(String s, String t) {
        if(s == null || t ==null)
        {
            return false;
        }
        if(s.length() != t.length())
        {
            return false;
        }

        HashMap<Character,Integer> map = new HashMap<>();

        for(int i = 0;i < s.length(); ++i)
        {
            char charA = s.charAt(i);
            map.put(charA, map.getOrDefault(charA, 0) + 1);

            char charB = t.charAt(i);
            map.put(charB, map.getOrDefault(charB, 0) - 1);
        }

        for(var e : map.entrySet())
        {
            if(e.getValue() != 0)
            return false;

        }
        return true;

    }
}
