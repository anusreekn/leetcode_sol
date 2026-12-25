class Solution:
    def containsDuplicate(self, nums: list[int]) -> bool:
        map={}
        flag=0
        for i in range(len(nums)):
            
            if nums[i] in map:
                flag=1
           
            map[nums[i]]=True
        if flag==0:
            return False
        else:
            return True

