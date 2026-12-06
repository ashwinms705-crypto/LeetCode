class Solution {
    public String resultingString(String s) {
        Stack<Character> st=new Stack<>();
        int n=s.length();
        for(int i=0;i<n;i++){
            if(!st.isEmpty() && (s.charAt(i)+1==st.peek() || s.charAt(i)-1==st.peek())){
                st.pop();
            }
            else if(!st.isEmpty() && ((st.peek()=='z' && s.charAt(i)=='a')||(st.peek()=='a' && s.charAt(i)=='z'))){
                st.pop();
            }
            else{
                st.push(s.charAt(i));
            }
        }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        sb.reverse();
        return sb.toString();
    }
}