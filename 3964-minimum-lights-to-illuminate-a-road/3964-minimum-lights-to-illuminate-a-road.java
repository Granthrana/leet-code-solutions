class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int[] arr=new int[n+1];
        for(int i=0;i<n;i++){
            if(lights[i]>0){
                int l=Math.max(0,i-lights[i]);
                int r=Math.min(n,i+lights[i]+1);
                arr[l]++;
                arr[r]--;
            }
        }
        int count=0;
        int ans=0;
        for(int i=0;i<n;i++){
            count += arr[i];
            if(count==0) {
                ans++;
                count++;
                arr[Math.min(i+3,n)]--;
            }
        }
        return ans;
    }
}