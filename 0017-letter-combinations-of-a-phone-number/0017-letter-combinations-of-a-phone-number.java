class Solution {
    public void func(int index,String digits,String arr[],StringBuilder s,List<String> ans){
        if(index==digits.length()){
            ans.add(s.toString());
            return;
        }

        String letters = arr[digits.charAt(index) - '0'];
 
        for (char letter : letters.toCharArray()) {
            s.append(letter);
            func(index + 1, digits, arr, s, ans);
            s.deleteCharAt(s.length() - 1);
        }

    }
    public List<String> letterCombinations(String digits) {
       
        String arr[]={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        List<String> ans=new ArrayList<>();
        if(digits.length()==0)
        return ans;
        StringBuilder s=new StringBuilder();
        func(0,digits,arr,s,ans);
        return ans;
    }
}