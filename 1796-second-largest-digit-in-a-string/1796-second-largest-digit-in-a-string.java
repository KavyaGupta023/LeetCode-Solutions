class Solution {
    public int secondHighest(String s) {
        int smax=-1;
        int max=-1;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch>=48 && ch<=57){
                int num=ch-'0';
                if(max<num){
                    smax=max;
                    max=num;
                }
                else if(num>smax && num<max){
                    smax=num;
                }
            }
        }
        if(smax==max) return -1;
        return smax;
    }
}