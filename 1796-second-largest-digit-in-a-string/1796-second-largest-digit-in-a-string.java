
class Solution {
    public int secondHighest(String s) {
        int max=-1;
        int sec=-1;

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);

            if(Character.isDigit(ch)){
                int d=ch-'0';

                if(d>max){
                    sec=max;
                    max=d;
                }
                else if(d<max && d>sec){
                    sec=d;
                }
            }
        }

        return sec;
    }
}
