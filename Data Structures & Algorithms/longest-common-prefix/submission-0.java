class Solution 
{
    public String longestCommonPrefix(String[] strs) 
    {
        String lcp = strs[0];
        boolean lcpfound = false;

        while(!lcpfound)
        {
            for (int i = 0; i < strs.length; i++)
            {
                if(!strs[i].startsWith(lcp))
                {
                    lcp = lcp.substring(0, lcp.length() - 1);
                    break;
                }
                else if(strs[i].startsWith(lcp) && (i == strs.length - 1))
                {
                    lcpfound = true;
                }
            }
        }
        return lcp;
    }
}