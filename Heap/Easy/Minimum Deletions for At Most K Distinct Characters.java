// LeetCode - 3545



// Approach 1 - Heap
// T.C. - O(n)
// S.C. - O(n)
class Solution {
    class Pair {
        char ch;
        int count;

        public Pair(char ch, int count){
            this.ch = ch;
            this.count = count;
        }
    }
    
    public int minDeletion(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];

        for(char ch : s.toCharArray()){
            freq[ch - 'a']++;
        }
        
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> a.count - b.count);

        for(int i = 0; i<26; i++){
            if(freq[i] != 0){
                pq.offer(new Pair((char) (i + 'a'), freq[i]));
            }
        }

        int minOps = 0;

        while(pq.size() > k){
            Pair curr = pq.poll();
            minOps += curr.count;
        }

        return minOps;
    }
}







// Approach 2 - Greedy
// T.C. - O(n)
// S.C. - O(n)
class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];

        for(int i = 0; i<n; i++){
            freq[s.charAt(i) - 'a']++;
        }

        List<Integer> list = new ArrayList<>();
        for(int num : freq){
            if(num > 0){
                list.add(num);
            }
        }

        Collections.sort(list);
        int count = list.size();
        int extra = 0;
        int i = 0;
        while(count > k && i < list.size()){
            count--;
            extra += list.get(i);
            i++;
        }

        return extra;
    }
}