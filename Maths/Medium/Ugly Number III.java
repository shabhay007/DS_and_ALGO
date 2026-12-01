// LeetCode - 1201



// Approach 1 - Simulation
// T.C. - O(n)
// S.C. - O(1)
class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long counter = 0;
        long result = -1;
        long j = a, k = b, l = c;

        while(counter != n){
            long min = Math.min(j, Math.min(k, l));

            if(min == j) j += a;
            else if(min == k) k += b;
            else l += c;

            if(result == min){
                continue;
            }

            result = min;
            counter++;
        }

        return (int) result;
    }
}






// Approach 2 - Maths
// T.C. - O(log(2 * 10^9))
// S.C. - O(1)
class Solution {
    public long gcd(long a, long b) {
        while(b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public long lcm(long a, long b) {
        return (a / gcd(a,b)) * b;
    }

    public long countUgly(long mid, int a, int b, int c){
        long count = mid/a + mid/b + mid/c
                    - mid/lcm(a,b) - mid/lcm(b,c) - mid/lcm(a, c)
                    + mid/lcm(lcm(a, b), c);

        return count;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1;
        long high = 2_000_000_000L;
        long ans = high;

        while(low <= high) {
            long mid = low + (high-low)/2;

            long count = countUgly(mid, a, b, c);

            if(count >= n) {
                ans = mid;
                high = mid-1;
            }
            else {
                low = mid+1;
            }
        }

        return (int) ans;
    }
}