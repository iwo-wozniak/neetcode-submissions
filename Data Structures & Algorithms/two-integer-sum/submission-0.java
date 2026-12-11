class Solution 
{
    public int[] twoSum(int[] nums, int target) 
    {
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
        int inverse;
        int[] ans = new int[2];
        for(int i = 0; i < nums.length; i++)
        {
            inverse = target - nums[i];
            if (map.containsKey(inverse))
            {
                if(i < map.get(inverse))
                {
                    ans[0] = i;
                    ans[1] = map.get(inverse);
                    return ans;
                }
                else
                {
                    ans[1] = i;
                    ans[0] = map.get(inverse);
                    return ans;
                }
            }
            else
            {
                map.put(nums[i], i);
            }
        }
        return ans;

    }
}
