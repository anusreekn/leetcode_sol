class Solution:
    def lengthOfLastWord(self, s: str) -> int:
        cnt=0;sp=0;started=False
        for i in range(len(s)-1,-1,-1):
            if s[i]==" ":
                if started==True:
                    break
                else:
                    continue
            else:
                started=True
                cnt=cnt+1
            
        return cnt

        