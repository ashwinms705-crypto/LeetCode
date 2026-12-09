class Solution {
    public boolean checkString(String s) {
        int n=s.length();
        int flag=0;
        int ind=n;
        for(int i=0;i<n;i++){
            if(s.charAt(i)=='b'){
                ind=i;
                break;
            }
        }
        
        for(int i=ind;i<n;i++){
            if(s.charAt(i)=='a') return false;
        }
        return true;
    }
}