class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        if(s ==null || s.length() ==0) return true;

        for(char c : s.toCharArray()){
            if(c == '['){
                st.push(']');
            }else if(c == '{'){
                st.push('}');
            }else if(c == '('){
                st.push(')');
            }else{
                if(st.isEmpty() || st.pop() != c) return false;
                //st.pop();
            }
        }
        return st.isEmpty();
    }
}
