class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] ans=new int[nums1.length];
        HashMap<Integer,Integer>map=new HashMap<>();
        Stack<Integer>st=new Stack<>();
        for(int i=0;i<nums2.length;i++){
            int curr=nums2[i];
            while(!st.isEmpty()&& curr>st.peek()){
                int small=st.pop();
                map.put(small,curr);
            }
             st.push(curr);
        }
           

            while(!st.isEmpty()){
                map.put(st.pop(),-1);
            }
        
        for(int i=0;i<nums1.length;i++){
            ans[i]=map.get(nums1[i]);
        }

       
        return ans;

    }
}