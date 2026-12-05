class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> hm = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            hm.put(nums[i], hm.getOrDefault(nums[i], 0) + 1);
        }

        List<Integer>[] freqArray = new List[nums.length + 1];

        for(Map.Entry<Integer, Integer> entry : hm.entrySet()){
            int currentValue = entry.getValue();
            int currentKey = entry.getKey();

            if(freqArray[currentValue] == null){
                freqArray[currentValue] = new ArrayList<>();
            }

            freqArray[currentValue].add(currentKey);
        }

        int index = 0;
        int[] res = new int[k];
        for(int i = freqArray.length-1; i >= 0 && index < k; i--){
            if(freqArray[i] == null){
                continue;
            }

           for (int val : freqArray[i]) { 
                res[index] = val;
                index++;
            }
        }

        return res;
    }
}
