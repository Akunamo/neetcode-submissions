class Solution {
   

    public int characterReplacement(String s, int k) {
       if(s.length() == 0)
       {
        return 0;
       } 
       if(s.length() == 1)
       {
        return 1;
       }

       int longest = 1;
       int maxFreq = 1;
       int[] windowFreq = new int[26];
       int left = 0;
       int right = 1;

       windowFreq[s.charAt(0) - 'A']++;
   
       while(left < right && right < s.length())
       {
        windowFreq[s.charAt(right) - 'A']++;
        maxFreq = getMax(windowFreq);

        boolean isValid = k >=  right + 1 - left - maxFreq ;

        while(!isValid)
        {
            windowFreq[s.charAt(left) - 'A']--;
            left++;
            maxFreq = getMax(windowFreq);
            isValid = k >= right + 1 - left - maxFreq ;
        }

        longest = Math.max(right + 1 - left, longest);
        right++;
       }

       return longest;
    }

    private int getMax(int[] nums)
    {
        int max = 0;
        for(int i: nums)
        {
            max = Math.max(i,max);
        }
        return max;
    }
}
