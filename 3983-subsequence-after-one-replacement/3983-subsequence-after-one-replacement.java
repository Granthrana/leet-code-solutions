class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n =s.length();
        int m =t.length();
        if(n>m) return false;
        int[] left=new int[n+1];
        int[] right=new int[n+1];
        left[0]=0;
        for(int i=0;i<n;i++){
            int j=left[i];
            while(j<m &&s.charAt(i) !=t.charAt(j)){
                j++;
            }
            left[i+1]=(j==m) ? m+1 : j+1;
        }
        right[n]=m;
        for (int i=n-1;i>=0;i--){
            int j=right[i+1]-1;
            while (j>=0 &&s.charAt(i) !=t.charAt(j)) {
                j--;
            }
            right[i]=j;
        }
        if (left[n]<=m) return true;
        for (int i=0;i<n;i++){
            if (left[i]<right[i+1]){
                return true;
            }
        }
        return false;
    }
}
