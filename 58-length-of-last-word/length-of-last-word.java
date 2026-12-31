class Solution {
    public int lengthOfLastWord(String s)
     {
        int count=0;
        int x=s.length();
        boolean started=false;
        for(int i=x-1;i>=0;i--)
        {
            if ((s.charAt(i) == ' '))
            {
                 
                if (started==true)
                    break;
                else
                    continue;
                

            } 
           
            else
            {
                started=true;
                count++;
            }
        }
        return count;
    }
}