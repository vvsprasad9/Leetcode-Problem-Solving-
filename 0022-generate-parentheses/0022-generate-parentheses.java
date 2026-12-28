class Solution {
    public static void rec(int open,int close,int n,StringBuilder st,List<String> ls){
      if(st.length() == n * 2){
         ls.add(st.toString());
         return;
      }
      if(open < n){
         st.append("(");
         rec(open + 1,close,n,st,ls);
         st.deleteCharAt(st.length()-1);
      }
      if(close < open){
         st.append(")");
         rec(open,close+1,n,st,ls);
         st.deleteCharAt(st.length()-1);
      }
   }
    public List<String> generateParenthesis(int n) {
        List<String>ls = new ArrayList<>();
        rec(0,0,n,new StringBuilder(),ls);
        return ls;
    }
}