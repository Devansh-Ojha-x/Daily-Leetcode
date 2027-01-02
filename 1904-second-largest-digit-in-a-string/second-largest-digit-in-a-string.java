class Solution {
    public int secondHighest(String s) {
        int digit[] =new int[s.length()];
        int count=0;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if (Character.isDigit(c)){
            digit[count]=c-'0';
            count++;
        }}
        int lar=-1,seclar=-1;
        for(int i=0;i<count;i++){
            int d=digit[i];
            if(d>lar){
                seclar=lar;
                lar=d;
            }
            else if(d>seclar && d < lar){
                seclar=d;
            }
        }
        return seclar;
    }
}