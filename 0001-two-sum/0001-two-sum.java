class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map=new HashMap<Integer,Integer>();
       for(int i=0;i<nums.length;i++){
            int add=target-nums[i];
            if(map.containsKey(add)){
                return new int[] {map.get(add),i};
    }
    else{
        map.put(nums[i],i);
    }
    
     }
     return new int[]{-1,-1};
    }
}
