
class Solution:
    def matchReplacement(self, s: str, sub: str, mappings: List[List[str]]) -> bool:
        mp = {}

        for a, b in mappings:
            mp.setdefault(a, set()).add(b)

        m = len(sub)

        for i in range(len(s) - m + 1):
            match = True

            for j in range(m):
                if s[i + j] != sub[j] and s[i + j] not in mp.get(sub[j], set()):
                    match = False
                    break

            if match:
                return True

        return False
