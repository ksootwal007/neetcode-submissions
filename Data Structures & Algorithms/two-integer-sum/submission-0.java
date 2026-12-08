class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> arrMap = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            int num = nums[i];
            int comp = target - num;
            if(arrMap.containsKey(comp)){
                return new int[] {arrMap.get(comp), i};
            }
            arrMap.put(num, i);
        }
        return new int[] {};
    }
}
