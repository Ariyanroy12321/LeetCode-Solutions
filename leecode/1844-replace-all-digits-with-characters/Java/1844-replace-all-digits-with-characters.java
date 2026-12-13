class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        StringBuilder sb = new StringBuilder("");
        int i=0;
        for(i=1;i<n;i=i+2)
        {
            char c=s.charAt(i);
            sb.append(s.charAt(i-1));
            sb.append((char)(s.charAt(i-1)+c-48));
        }
        if(n%2 != 0)
        {
            sb.append(s.charAt(i-1));
        }
        String x=sb.toString();
        return x;
    }
}