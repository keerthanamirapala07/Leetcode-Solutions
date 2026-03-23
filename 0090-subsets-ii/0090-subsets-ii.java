class Solution {
    void backtrack(int index, int [] arr,List<List<Integer>>result,List<Integer>curr){
        result.add(new ArrayList<>(curr));
        for(int i=index;i<arr.length;i++){
            if(i>index && arr[i] == arr[i-1]){
                continue;
            }
            curr.add(arr[i]);
            backtrack(i+1,arr,result,curr);
            curr.remove(curr.size()-1);
        }
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
       List<List<Integer>> result = new ArrayList<>();
       Arrays.sort(nums);
       backtrack(0,nums,result,new ArrayList<>());
       return result; 
    }
}