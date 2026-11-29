class Solution {
    public int reverseDigits(int n) {
        int revNum = 0;
        if(n == 1){
            return 1;
        }
        while(n > 0){
            int lastDigit = n % 10;
            revNum = revNum * 10 + lastDigit;
            n = n/10;
        }
        return revNum;
    }
}