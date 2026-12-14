class Solution {
    public int lengthOfLongestSubstring(String s) {

        if(s.length() == 0)
        {
            return 0;
        }
        if(s.length() == 1)
        {
            return 1;
        }
       int longest = 1;
       int left = 0;
       int right = left + 1;
        
       HashSet<Character> set = new HashSet<>();
        set.add(s.charAt(0));

       while(left < right && right < s.length())
       {
        while(right < s.length() - 1 && set.contains(s.charAt(right)))  
        { 
            set.remove(s.charAt(left));
            left++;
        }
        set.add(s.charAt(right));
        longest = Math.max(set.size(),longest);
        right++;
       }

       return longest;
    }
}
