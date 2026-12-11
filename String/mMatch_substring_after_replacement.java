class Solution:
    def matchReplacement(self, s: str, sub: str, mappings: list[list[str]]) -> bool:
        n = len(s)
        m = len(sub)
        a = defaultdict(set)
        for i, j in mappings:
            a[i].add(j)

        for i in range(n - m + 1):
            ok = True                      
            for j in range(m):
                if s[i+j] != sub[j]:
                    if s[i+j] not in a[sub[j]]:
                        ok = False
                        break
            if ok:                        
                return True
        return False
