class Solution {
    public boolean isPowerOfTwo(int n) {
        if (n ==1) return true;

        if (n <=0) return false;  // n ==0 is false because "Can n be written as 2^k for some integer k ≥ 0?"

        if(n%2 != 0 ){
            return false;
        }
        
        return isPowerOfTwo(n/2);

    }
}