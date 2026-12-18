class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        List<Integer>  list1=new ArrayList<>();
        List<Integer>  list2=new ArrayList<>();
        ArrayList<Integer> ad =new ArrayList<>();
        ArrayList<Integer> ad2 =new ArrayList<>();

        for(int num:nums1){
            list1.add(num);
        }

         for(int num:nums2){
            list2.add(num);
        }

        for(int i=0;i<nums1.length;i++){
            if(!list2.contains(nums1[i]) && !ad.contains(nums1[i])){
                ad.add(nums1[i]);
            }
        }

         for(int i=0;i<nums2.length;i++){
            if(!list1.contains(nums2[i]) && !ad2.contains(nums2[i])){
                ad2.add(nums2[i]);
            }
        }
        List<List<Integer>> result = new ArrayList<>();

result.add(ad);
result.add(ad2);


        return result;
    }
}