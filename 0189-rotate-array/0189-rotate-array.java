class Solution {
    public void rotate(int[] nums, int k) {
      int[] temp=new int[nums.length];
        int n=nums.length;
           k = k % n;
        for(int i = 0; i < k; i++) {
    temp[i] = nums[n-k+i];
}
         for(int i = 0; i <n-k; i++) {
    temp[k+i] = nums[i];
}
           
       

        for(int i = 0; i < n; i++){
    nums[i] = temp[i];
}
    }
}