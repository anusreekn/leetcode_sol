class Solution:
    def twoSum(self, nums: list[int], target: int) -> list[int]:
        Map={}
        
        for i in range(len(nums)):
            com=target-nums[i]
            if com in Map:
                return [Map.get(com),i]
            Map[nums[i]]=i


        