class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if(strs.length == 0)
        return new ArrayList();

        HashMap<String, List<String>> map = new HashMap<>();
        for(String s: strs)
        {
            int[] int26 = new int[26];

            for(int i = 0;i < s.length(); ++i)
            {
                int26[s.charAt(i) - 'a']++;
            }
            String key = Arrays.toString(int26);

            map.computeIfAbsent(key, k -> new ArrayList()).add(s);
        }

        return new ArrayList(map.values());
    }
}
