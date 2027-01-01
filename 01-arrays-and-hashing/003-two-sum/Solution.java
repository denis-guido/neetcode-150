import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            int difference = target - nums[i];
            Integer index = map.get(difference);
            if(index != null){
                return new int[]{index, i};
            } 
            map.put(nums[i], i);
        }
        return new int[]{};
    }
}
