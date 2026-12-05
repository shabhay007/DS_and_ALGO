// LeetCode - 3561



// Approach 1 - Stack
// T.C. - O(n)
// S.C. - O(n)
class Solution {
    public boolean isAdjacent(int i, String s, char ch){
        char target = s.charAt(i);
        int diff = Math.abs(target - ch);

        return diff == 1 || diff == 25;
    }

    public String resultingString(String s) {
        int n = s.length();
        Stack<Character> stack = new Stack<>();

        for(int i = 0; i<n; i++){
            if(!stack.isEmpty() && isAdjacent(i, s, stack.peek())){
                stack.pop();
            }
            else{
                stack.add(s.charAt(i));
            }
        }

        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()){
            sb.insert(0, stack.pop());
        }

        return sb.toString();
    }
}