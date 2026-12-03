class Solution {
    public int largestAltitude(int[] gain) {
        int x=0,y=0;
     for (int i = 0; i < gain.length; i++) {
            x+=gain[i];
            if (x>y) {
                y=x;
            }
        }
        
        return y;

    }
}
