class Solution {
    public boolean isValid(String s) {
        ArrayDeque<Character> stack = new ArrayDeque<>();

        HashMap<Character,Character> openP = new HashMap();
        openP.put('(',')');
        openP.put('[',']');
        openP.put('{','}');

        for(int i = 0;i < s.length();++i)
        {
            char p = s.charAt(i);
            if(openP.containsKey(p))
            {
               stack.add(p); 
            } else {
                if(stack.size() != 0 && openP.get(stack.peekLast()) == p)
                {
                    stack.removeLast();
                } else {
                    return false;
                }
            }
        }

        return stack.size() == 0;
    }
}
