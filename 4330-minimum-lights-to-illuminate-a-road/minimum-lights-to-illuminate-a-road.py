
class Solution:
    def minLights(self, lights: List[int]) -> int:
        n = len(lights)
        diff = [0] * (n + 1)

        for i in range(n):
            if lights[i] > 0:
                l = max(0, i - lights[i])
                r = min(n - 1, i + lights[i])

                diff[l] += 1
                diff[r + 1] -= 1

        ans = 0
        active = 0
        i = 0

        while i < n:
            active += diff[i]

            if active > 0:
                i += 1
            else:
                ans += 1

                pos = min(n - 1, i + 1)
                l = max(0, pos - 1)
                r = min(n - 1, pos + 1)

                diff[l] += 1
                diff[r + 1] -= 1

                active += 1
                i += 1

        return ans
