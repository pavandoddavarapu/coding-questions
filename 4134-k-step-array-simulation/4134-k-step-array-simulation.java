class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int j=0;
        int[] ans=new int[nums.length];
        for(int i=0;i<ans.length;i++)ans[i]=nums[i];
        
        while(j<k){
            ans=nums.clone();
        for(int i=0;i<nums.length;i++){
            int a=nums[i];
            if(i>0 && nums[i]>nums[i-1])ans[i]++;
            if(i<nums.length-1 && a<=nums[i+1])ans[i]--;
        }
            j++;nums=ans;}
        return nums;
    }
}