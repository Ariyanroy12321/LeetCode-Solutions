class Solution {
    public int longestConsecutive(int[] nums) {
        
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<nums.length;i++)
        {
            set.add(nums[i]);
        }
        int max=0;
        int c=0;
        for(int i=0;i<nums.length;i++)
        {
            if(set.contains(nums[i]))
            {
                System.out.println(nums[i]);
                int x=1;
                while(set.contains(nums[i]+x))
                {
                    c++;
                    set.remove(nums[i]+x);
                    x++;
                }
                x=1;
                while(set.contains(nums[i]-x))
                {
                    c++;
                    set.remove(nums[i]-x);
                    x++;
                }
                c++;
                set.remove(nums[i]);
            }
            max=Math.max(max,c);
            c=0;
        }
        return max;
    }
}