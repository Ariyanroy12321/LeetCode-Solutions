class Solution {
    public int[] plusOne(int[] digits) {
        
        int carry=1;
        for(int i=digits.length-1;i>=0;i--)
        {
            if(digits[i]+carry > 9)
            {
                digits[i]=0;
                carry=1;
            }
            else
            {
                digits[i]+=1;
                carry=0;
            }

            if(carry==0)
            {
                break;
            }
        }
        if(carry==1)
        {
            int[] x=new int[digits.length+1];
            for(int i=0;i<digits.length;i++)
            {
                x[i+1]=digits[i];
            }
            x[0]=1;
            return x;
        }
        return digits;
    }
}