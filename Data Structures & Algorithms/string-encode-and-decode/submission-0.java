class Solution {

    public String encode(List<String> strs) {
            StringBuilder strBuilder = new StringBuilder();
            for(String s:strs)
            {
                strBuilder.append(s.length());
                strBuilder.append("#");
                strBuilder.append(s);
            }
            return  strBuilder.toString();
    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();

        int i = 0;
        while(i < str.length())
        {
            int hashIndex = str.indexOf('#',i);
            int len = Integer.parseInt(str.substring(i, hashIndex));
            int wordIndex = hashIndex + 1;

            String word = str.substring(wordIndex, wordIndex + len);
            list.add(word);

            i = wordIndex + len;
        }
        return list;
    }
}
