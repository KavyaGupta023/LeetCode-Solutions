class Solution {
    public void func(int candidates[],int i,int target,List<Integer> list,List<List<Integer>> ans){
        if(i==candidates.length){
           if(target==0){
            ans.add(new ArrayList<>(list));
           }
            return;

        }
        if(candidates[i]<=target){
        list.add(candidates[i]);
        func(candidates,i,target-candidates[i],list,ans);
        list.remove(list.size()-1);
        }
        func(candidates,i+1,target,list,ans);
        
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<Integer> list=new ArrayList<>();
        List<List<Integer>> ans=new ArrayList<>();
        func(candidates,0,target,list,ans);
        return ans;
    }
}