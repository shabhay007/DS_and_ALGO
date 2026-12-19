// LeetCode - 1961



// Approach 1 - String
// T.C. - O(n)
// S.C. - O(n)
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String str = "";

        for(String word : words){
            str += word;

            if(str.equals(s)){
                return true;
            }
        }

        return false;
    }
}






// Approach 2 - String + Slight improvement in Approach 1
// T.C. - O(n)
// S.C. - O(n)
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String str = "";

        for(String word : words){
            str += word;

            if(str.equals(s)){
                return true;
            }

            if(str.length() > s.length()){
                return false;
            }
        }

        return false;
    }
}