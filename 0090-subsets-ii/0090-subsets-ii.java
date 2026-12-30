class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result =new ArrayList<>();
        Arrays.sort(nums);
        sub(0,nums,new ArrayList<>(),result);
        return result;


    }
    public void sub(int ind,int[]nums,List<Integer>current,List<List<Integer>>result){
        
            result.add(new ArrayList<>(current));
        
        for(int i=ind;i<nums.length;i++){
            if(i>ind && nums[i]==nums[i-1]) continue;

            current.add(nums[i]);
            sub(i+1,nums,current,result);
            current.remove(current.size()-1);
        }
        
    }
}