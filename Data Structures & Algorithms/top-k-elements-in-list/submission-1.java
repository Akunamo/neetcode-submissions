class Solution {
    public int[] topKFrequent(int[] nums, int k) {
                HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; ++i)
        {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        List<Integer>[] freqArray = new List[nums.length + 1];

        for (var e : map.entrySet())
        {
            int freq = e.getValue();
            if(freqArray[freq] == null)
                freqArray[freq] = new ArrayList<Integer>();

            freqArray[freq].add(e.getKey());
        }

        int[] topKFreq = new int[k];
        int foundCount = 0;
        for (int i = freqArray.length - 1; i >= 0; --i)
        {
            if(freqArray[i] != null )
            for (var e : freqArray[i])
            {
                if (foundCount == k)
                {
                    return topKFreq;
                }

                topKFreq[foundCount] = e;
                foundCount++;
            }
        }
        return topKFreq;
    }
}
