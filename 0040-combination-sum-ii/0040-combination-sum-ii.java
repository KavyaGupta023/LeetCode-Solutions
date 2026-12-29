class Solution {
    public void func(int candidates[],int ind,int target,List<Integer> list,List<List<Integer>>ans){
        if(target==0){
            ans.add(new ArrayList<>(list));
            return;
        }

        for(int i=ind;i<candidates.length;i++){
            if(i>ind && candidates[i-1]==candidates[i])
            continue;
            if(candidates[i]>target)
            break;
            list.add(candidates[i]);
            func(candidates,i+1,target-candidates[i],list,ans);
            list.remove(list.size()-1);
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<Integer> list=new ArrayList<>();
        List<List<Integer>> ans=new ArrayList<>();
        Arrays.sort(candidates);
        func(candidates,0,target,list,ans);
        return ans;
    }
}