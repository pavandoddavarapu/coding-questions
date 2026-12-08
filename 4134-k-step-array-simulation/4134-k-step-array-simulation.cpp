class Solution {
public:
    vector<int> simulateArray(vector<int>& nums, int k) {
        int n = nums.size();
        vector<int> prev(n,2);
        vector<int> dee(n,0);
        
        for(int i=0; i<k; i++) {
            for(int j=0; j<n; j++) {
                int d = 0;
                if(j>0 && nums[j] > nums[j-1]) {
                    ++d;
                }
                if(j + 1 <n && nums[j] <= nums[j+1]) {
                    --d;
                }
                dee[j] = d;
            }
            if(dee == prev) {
                long long remain = k - i;
                for(int j=0; j<n; j++) {
                    nums[j] = static_cast<int>(nums[j] + remain * dee[j]);
                }
                break;
            }
            for(int j=0; j<n; j++) {
                nums[j] += dee[j];
            }
            prev = dee;
        }
        return nums;
    }
};