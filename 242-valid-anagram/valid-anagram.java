class Solution {
    public boolean isAnagram(String s, String t)
     {
        char ch;
        HashMap<Character,Integer> map=new HashMap<>();
        HashMap<Character,Integer> map1=new HashMap<>();
        if(s.length()!=t.length())
        {
            return false;
        }
        for(int i=0;i<s.length();i++)
        {
            ch=s.charAt(i);
            if (map.containsKey(ch))
            {
                map.put(ch,map.get(ch)+1);
            }
            else
            {
                map.put(ch,1);
            }
        }
        for(int i=0;i<t.length();i++)
        {
            ch=t.charAt(i);
            if (map1.containsKey(ch))
            {
                map1.put(ch,map1.get(ch)+1);
            }
            else
            {
                map1.put(ch,1);
            }
        }
        for(int i=0;i<s.length();i++)
        {
            ch=s.charAt(i);
             if(!map1.containsKey(ch))
            {
                return false;
            }
            if(!map.get(ch).equals(map1.get(ch)))
            {
                return false;
            }

        }
        return true;
       
        
    }
}