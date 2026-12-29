class Solution {
    public void func(int nums[],int i,List<Integer> list,List<List<Integer>> ans){
        if(nums.length==i){
            ans.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[i]);
        func(nums,i+1,list,ans);
        list.remove(list.size()-1);
        func(nums,i+1,list,ans);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> list=new ArrayList<>();
        List<List<Integer>> ans=new ArrayList<>();
        func(nums,0,list,ans);
        return ans;
    }
}