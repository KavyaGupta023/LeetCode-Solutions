class Solution {
    public void func(int open,int close,int n,String s,List<String> ans){
        if(s.length()==n*2){
            ans.add(s);
            return ;
        }
        if(open<n)
        func(open+1,close,n,s+"(",ans);
        if(close<open)
        func(open,close+1,n,s+")",ans);
    }
    public List<String> generateParenthesis(int n) {
        List<String> ans=new ArrayList<>();
        func(0,0,n,"",ans);
        return ans;
    }
}