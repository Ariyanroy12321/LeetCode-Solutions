class Solution {
    public long maxProduct(int[] nums) {
        int a=(nums[0]<0)?nums[0]*-1:nums[0],
        b=Integer.MIN_VALUE;
        for(int i=1;i<nums.length;i++)
        {
            int x=(nums[i]<0)?nums[i]*-1:nums[i];
            if(x>=a)
            {
                b=a;
                a=x;
            }
            else if(x>b)
            {
                b=x;
            }
        }
        System.out.println(a+" "+b);
        return (long)a*b*100000;
    }
}