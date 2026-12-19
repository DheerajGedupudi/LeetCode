class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int index = 0;
        for (String w : words)
        {
            int len = w.length();
            if (hasString(s, index, w))
            {
                index += len;
            }
            else
            {
                return false;
            }
            if (index==s.length())
            {
                return true;
            }
        }
        return false;
    }

    private boolean hasString(String s, int index, String w)
    {
        int len = w.length();
        int end = index+len;
        if (s.length()<end)
        {
            return false;
        }
        for (int i=0; i<len; i++)
        {
            if (w.charAt(i)!=s.charAt(index+i))
            {
                return false;
            }
        }
        return true;
    }
}