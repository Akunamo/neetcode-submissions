class Solution {
    public String minWindow(String s, String t) {
        int left = 0;
        int right = 0;
        int bestStart = 0;
        int bestLen = Integer.MAX_VALUE;

        int[] matcher = new int[128];
        int negCount = t.length();
        for(int i = 0;i < t.length();++i)
        {
            matcher[t.charAt(i)]--;
        }

        while(right < s.length())
        {
            if(++matcher[s.charAt(right)] <= 0)
            {
                negCount--;
            }
            while(negCount == 0)
            {
                int windowLen = right - left + 1;
                if(bestLen > windowLen)
                {
                    bestLen = windowLen;
                    bestStart = left;
                }

                if(--matcher[s.charAt(left)] < 0)
                {
                    negCount++;
                }
                left++;
            }
            right++;
        }
        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLen);
    }
}
