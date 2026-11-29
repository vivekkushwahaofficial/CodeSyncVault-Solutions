class Solution {
  public boolean isPalindrome(int n) {
    n = Math.abs(n);
    int num = n;
    int revNum = 0;
    while (n > 0) {
      int lastDigit = n % 10;
      revNum = revNum * 10 + lastDigit;
      n = n / 10;
    }
    if (num == revNum) {
      return true;
    }
    return false;
  }
}