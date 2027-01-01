class Solution {
    public boolean palindrome(String s,int start,int end){
        while(start<end){
            if(s.charAt(start)!=(s.charAt(end)))
            return false;
            start++;
            end--;
        }
        return true;
    }
    public void func(String s,int i,List<String> list,List<List<String>> ans){
        if(i==s.length()){
            ans.add(new ArrayList<>(list));
            return;
        }
       for(int j=i;j<s.length();j++){
        if(palindrome(s,i,j)){
            list.add(s.substring(i,j+1));
            func(s,j+1,list,ans);
            list.remove(list.size()-1);
        }
       }
    }
    public List<List<String>> partition(String s) {
        List<String> list=new ArrayList<>();
        List<List<String>> ans=new ArrayList<>();
        func(s,0,list,ans);
        return ans;
    }
}