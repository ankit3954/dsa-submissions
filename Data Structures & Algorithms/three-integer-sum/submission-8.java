class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();

        for(int i = 0; i <= nums.length - 3; i++){
            if(i > 0 && (nums[i] == nums[i-1])){
                continue;
            }
            for(int j = i+1, k = nums.length - 1; j < k;  ){
                if((j > i+1) && (nums[j] == nums[j-1])){
                    j++;
                    continue;
                }else if((k < nums.length - 1) && (nums[k] == nums[k+1])){
                    k--;
                    continue;
                }else if(nums[i] == -(nums[j] + nums[k])){
                    List<Integer> triplets = new ArrayList<>();
                    triplets.add(nums[i]);
                    triplets.add(nums[j]);
                    triplets.add(nums[k]);
                    res.add(triplets);
                    j++;
                    k--;
                }else{
                    if(nums[i] > -(nums[j] + nums[k])){
                        k--;
                    }else{
                        j++;
                    }
                }
            }
        }

        return res;
    }
}
