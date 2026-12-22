class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(char c : s.toCharArray()) {
            freq[c-'a']++;
        }
        int[] count = new int[26];
        int n = 0;
        for(int f : freq) {
            if(f > 0) {
                count[n++] = f;
            }
        }
        Arrays.sort(count,0,n);
        int ans = 0;
        for(int i = 0; i < n-k; i++) {
            ans += count[i];
        }
        return ans;
    }
}
