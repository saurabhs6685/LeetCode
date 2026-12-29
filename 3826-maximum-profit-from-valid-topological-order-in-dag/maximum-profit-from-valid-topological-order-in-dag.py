
class Solution:
    def maxProfit(self, n: int, edges: List[List[int]], score: List[int]) -> int:
        pre = [0] * n

        for u, v in edges:
            pre[v] |= (1 << u)

        size = 1 << n
        dp = [-1] * size
        dp[0] = 0

        for mask in range(size):
            if dp[mask] == -1:
                continue

            pos = mask.bit_count() + 1

            for i in range(n):
                if mask & (1 << i):
                    continue

                if (pre[i] & mask) == pre[i]:
                    new_mask = mask | (1 << i)

                    dp[new_mask] = max(
                        dp[new_mask],
                        dp[mask] + score[i] * pos
                    )

        return dp[size - 1]
