// class Solution {
//     public int nthUglyNumber(int n, int a, int b, int c) {
//         int count = 0;
//         int num = 1;
//         while (count < n) {
//             if (num % a == 0 || num % b == 0 || num % c == 0) {
//                 count++;
//             }
//             if (count == n) {
//                 return num;
//             }
//             num++;
//         }
//         return -1;
//     }
// }
// time limit exceed 
