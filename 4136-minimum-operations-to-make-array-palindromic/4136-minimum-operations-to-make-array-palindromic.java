class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<n; i++){
            map.put(nums[i], nums[i]);
        }

        int ans = 0;
        for(int i=0; i<n/2; i++){

            int a = nums[i];
            int b = nums[n-i-1];

            int findA = find(a, map);
            int findB = find(b, map);

            if(findA != findB){
                map.put(findA, findB);
                ans++;
            }
        }

        return ans;
    }

    public int find(int x, Map<Integer, Integer> map){
        if(map.get(x) != x){
            map.put(x, find(map.get(x), map));
        }

        return map.get(x);
    }
}