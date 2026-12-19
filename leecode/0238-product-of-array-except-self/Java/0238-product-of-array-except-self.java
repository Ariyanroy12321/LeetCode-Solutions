class Solution {
    public int[] productExceptSelf(int[] nums) {
        int pro=1;
        boolean z=false;
        int[] ans= new int[nums.length];
        int n=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i] == 0)
            {
                z=true;
                n++;
            }
            else
            {
                pro*=nums[i];
            }
        }
        if(n > 1)
        {
            return ans;
        }
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i] == 0)
            {
                ans[i] = pro; 
            }
            else if(!z)
            {
                ans[i]=pro/nums[i];
            }
        }
        return ans;
    }
}