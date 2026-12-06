class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        int n = nums.length;
        long prefSum = 0;
        for(int i=0; i<n; i++){
            prefSum += nums[i];
        }

        if(prefSum == k) return new int[]{};
        Arrays.sort(nums);

        long pref = 0;
        for(int i=0; i<n; i++){
            pref += nums[i];

            if(pref == k){
                if(nums[i] < nums[n-1]){
                    swap(nums, i, n-1);
                }
                else{
                    int j = 0;
                    // while(j < i && nums[j] == nums[i]){
                    //     j++;
                    // }
                    if(nums[j] == nums[i]) return new int[]{};
                    if(j == i) return new int[]{};
                    swap(nums, j, n-1);
                }
            }
        }

        return nums;
    }

    public void swap(int[] nums, int i, int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}