class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n=nums.length;
        Stack<Integer>st=new Stack<>();
        int[]ans=new int[n];
        Arrays.fill(ans,-1);
        for(int i=2*n-1;i>=0;i--){
            int s=i%n;
            while(!st.isEmpty()&& nums[st.peek()]<=nums[s]){
                st.pop();
            }
            if(!st.isEmpty()){
                ans[s]=nums[st.peek()];
            }
            st.push(s);

            
        }
    return ans;
    }
}