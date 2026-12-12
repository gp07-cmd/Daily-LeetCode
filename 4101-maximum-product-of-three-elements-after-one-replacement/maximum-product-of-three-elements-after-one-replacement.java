class Solution {
    public long maxProduct(int[] nums) {
        int max1=Integer.MIN_VALUE;
        int max2=Integer.MIN_VALUE;
        for(int num:nums){
            num=Math.abs(num);
            if(max1<=num){
                max2=max1;
                max1=num;
            }
            else if(max2<num) max2=num;
        }
        if(max1*max2>0) return (long)max1*max2*100000;
        else return (long)max1*max2*(-100000);
    }
}