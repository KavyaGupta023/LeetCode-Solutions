class Solution {
    public void func(int k,int n,int i,List<Integer> list,List<List<Integer>> ans){
        if(list.size()==k){
            int s=0;
            for(int j=0;j<list.size();j++){
                s+=list.get(j);
            }
            if(s==n)
            ans.add(new ArrayList<>(list));
            return;
        }
        if(i>9)
        return;

        
            list.add(i);
            func(k,n,i+1,list,ans);
            list.remove(list.size()-1);
            func(k,n,i+1,list,ans);
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<Integer> list=new ArrayList<>();
        List<List<Integer>> ans=new ArrayList<>();
        func(k,n,1,list,ans);
        return ans;
    }
}