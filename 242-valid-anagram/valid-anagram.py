class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        if (len(s)!=len(t)):
            return False
        map={}
        map1={}
        for i in range(len(s)):
            if s[i] in map:
                map[s[i]]+=1
            else:
                map[s[i]]=1
        for i in range(len(t)):
            if t[i] in map1:
                map1[t[i]]+=1
            else:
                map1[t[i]]=1
     
        for i in range(len(s)):
                ch=s[i]
                if ch not in map:
                    return False
                if ch not in map1:
                    return False
                if map[ch]!=map1[ch]:
                    return False
        return True

        
        