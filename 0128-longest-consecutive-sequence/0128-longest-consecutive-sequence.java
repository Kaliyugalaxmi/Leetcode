class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int min = 0;
        int count=0;
        int maxlength=0;
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }
        for (int num : set) {
            count=1;
            if (!set.contains(num - 1)) {
                min = num;

                while (set.contains(num + 1)) {
                    num++;
                    count++;
                }
            }
            if(maxlength<count){
                maxlength=count;
            }

        }
        
        return maxlength;
    }
}