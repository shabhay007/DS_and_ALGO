// LeetCode - 2086



// Approach 1 - Greedy
// T.C. - O(n)
// S.C. - O(1)
class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int result = 0;

        for(int i = 0; i<n; i++){
            if(hamsters.charAt(i) == 'H'){
                if(i+1 < n && hamsters.charAt(i+1) == '.'){
                    result++;
                    i += 2; // skipping the next two position as it is shared by two
                }
                else if(i-1 >= 0 && hamsters.charAt(i-1) == '.'){
                    result++;
                }
                else{
                    return -1;
                }
            }
        }

        return result;
    }
}