class Solution {
    public int largestAltitude(int[] gain) {
        int[] temp=new int[gain.length];
        for (int i = 0; i < gain.length; i++) {
    if (i == 0) {
        temp[i] = gain[i];
    } else {
        temp[i] = temp[i - 1] + gain[i];
    }
}
        int max=0;
        for(int i=0;i<temp.length;i++){
            if(temp[i]>=max){
                max=temp[i];
            }
        }
        return max;
    }
}