class Solution {
    public boolean areOccurrencesEqual(String s) {
        int max=0;
        for(int i=0;i<s.length();i++)
        {
            int count=0;
            for(int j=0;j<s.length();j++)
            {
                if(s.charAt(i)==s.charAt(j))
                {
                    count++;
                }
            }
           if(i==0)
           {
            max=count;
           }
           else if(max!=count)
           return false;
        }
        return true;
    }
}
