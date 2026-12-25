class Solution {
    public int pivotIndex(int[] nums) {
        int total=0;
        int[] temp=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            total+=nums[i];
        }
        int left=0;
        int right=0;
        int middle=0;
        for(int i=0;i<nums.length;i++){
            middle=nums[i];
            right=0;
            right=total-left-middle;
            if(right==left){
                return i;
            }
            else{
                left=left+nums[i];
            }
        }
        return -1;
    }
}