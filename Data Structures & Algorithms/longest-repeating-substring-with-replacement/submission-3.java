class Solution {
   int longest = 1;
       int maxFreq = 1;
       int[] windowFreq = new int[26];
       int left = 0;
       int right = 1;

    public int characterReplacement(String s, int k) {
       if(s.length() == 0)
       {
        return 0;
       } 
       if(s.length() == 1)
       {
        return 1;
       }
        longest = 1;
       maxFreq = 1;
       windowFreq = new int[26];
       left = 0;
       right = 1;
       

       windowFreq[s.charAt(0) - 'A']++;
   
       while(left < right && right < s.length())
       {
        windowFreq[s.charAt(right) - 'A']++;
        maxFreq = getMax();

        boolean isValid = k >=  right + 1 - left - maxFreq ;

        while(!isValid)
        {
            windowFreq[s.charAt(left) - 'A']--;
            left++;
            maxFreq = getMax();
            isValid = k >= right + 1 - left - maxFreq ;
        }

        longest = Math.max(right + 1 - left, longest);
        right++;
       }

       return longest;
    }

    private int getMax()
    {
        int max = 0;
        for(int i: windowFreq)
        {
            max = Math.max(i,max);
        }
        return max;
    }
}
