class Solution {
    public int minOperations(int[] nums) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<nums.length;i++)hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
        int ans=0;
        for(Map.Entry<Integer,Integer> entry:hm.entrySet()){
            int a=entry.getValue();
            if(a==1)return -1;
            ans+=a/3;
            if(a%3!=0)ans++;
        }
        return ans;
    }
}