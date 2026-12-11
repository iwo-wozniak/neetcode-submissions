
class Solution 
{
    
    HashSet<Integer> set = new HashSet<Integer>();
    public boolean hasDuplicate(int[] nums) 
    {
        for(int num:nums)
        {
            if(set.contains(num))
            {
                return true;
            }
            else
            {
                set.add(num);
            }
            
        }
        return false;
    }
}