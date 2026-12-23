class Solution {
   

    public int characterReplacement(String s, int k) {
       
       int longest = 0;
       int maxFreq = 0;
       int[] windowFreq = new int[26];
       int left = 0;
       int right = 0;
       

   
       while(right < s.length())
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

    private int getMax(int[] windowFreq)
    {
        int max = 0;
        for(int i: windowFreq)
        {
            max = Math.max(i,max);
        }
        return max;
    }
}
