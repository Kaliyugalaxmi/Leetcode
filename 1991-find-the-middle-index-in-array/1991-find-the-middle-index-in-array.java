class Solution {
    public int findMiddleIndex(int[] nums) {
        int[] temp=new int[nums.length];
        int total=0;
        for(int i=0;i<nums.length;i++){
            total=total+nums[i];
        }
        int right=0;
        int left=0;
        int middle=0;
        for(int i=0;i<nums.length;i++){
            middle=nums[i];
            right=0;
          
                right=total-left-middle;
                if(right==left){
                    return i;
                }else{
                    left=left+nums[i];
                }
            
        }
        return -1;
    }
}