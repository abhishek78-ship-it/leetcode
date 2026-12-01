# // class Solution {
# //     public int nthUglyNumber(int n, int a, int b, int c) {
# //         int count = 0;
# //         int num = 1;
# //         while (count < n) {
# //             if (num % a == 0 || num % b == 0 || num % c == 0) {
# //                 count++;
# //             }
# //             if (count == n) {
# //                 return num;
# //             }
# //             num++;
# //         }
# //         return -1;
# //     }
# // }
# // time limit exceed 
import math

class Solution:
    def nthUglyNumber(self, n: int, a: int, b: int, c: int) -> int:

        def lcm(x, y):
            return (x * y) // math.gcd(x, y)

        ab = lcm(a, b)
        bc = lcm(b, c)
        ac = lcm(a, c)
        abc = lcm(a, bc)

        def m_c(mid):
            return (mid // a + mid // b + mid // c
                    - mid // ab - mid // bc - mid // ac
                    + mid // abc)

        l = 1
        h = n * min(a, b, c)

        while l < h:
            mid = (l + h) // 2

            if m_c(mid) < n:
                l = mid + 1
            else:
                h = mid

        return l
