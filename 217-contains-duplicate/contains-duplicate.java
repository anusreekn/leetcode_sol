class Solution {
    public boolean containsDuplicate(int[] nums)
     {
        HashMap<Integer,Boolean> map=new HashMap<>();
        int flag=0;
        for(int i=0;i<nums.length;i++)
        {
            if (map.containsKey(nums[i]))
            {
                flag=1;
            }
            map.put(nums[i],true);

        }
        if (flag==0)
        {
            return false;
        }
        else
        {
            return true;
        }
    }
}