class Solution {
    public boolean canAliceWin(int n) {
        int num=n;
       
        int i=0;
        while(num>=0){
            if(num<(10-i)){
                if(i%2==0) return false;
            }
            num=num-(10-i);
            i++;
        }
        return true;
    }
}