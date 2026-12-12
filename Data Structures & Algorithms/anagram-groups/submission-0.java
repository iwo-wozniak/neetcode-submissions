class Solution 
{
    public List<List<String>> groupAnagrams(String[] strs) 
    {
        List<List<String>> ans = new ArrayList<>();
        if(strs == null || strs.length == 0)
        {
            return ans;
        }
        
        HashMap<String, List<String>> map = new HashMap<String, List<String>>();
        
        String sortedWord;
        for(int i = 0; i<strs.length; i++)
        {
            char[] chars = strs[i].toCharArray();
            Arrays.sort(chars);
            sortedWord = new String(chars);

            if (map.containsKey(sortedWord))
            {
                map.get(sortedWord).add(strs[i]);
            }
            else
            {
                map.put(sortedWord, new ArrayList<String>());
                map.get(sortedWord).add(strs[i]);
            }
        }

        for(List<String> group : map.values())
        {
            ans.add(group);
        }

        return ans;
    }
}
