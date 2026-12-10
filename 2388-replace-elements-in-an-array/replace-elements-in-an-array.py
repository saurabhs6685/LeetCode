
class Solution:
    def arrayChange(self, nums: List[int], operations: List[List[int]]) -> List[int]:
        mp = {num: i for i, num in enumerate(nums)}

        for old, new in operations:
            idx = mp[old]
            nums[idx] = new

            del mp[old]
            mp[new] = idx

        return nums
