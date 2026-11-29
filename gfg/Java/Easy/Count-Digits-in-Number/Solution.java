class Solution {
  public int countDigits(int n) {
    int counter = 0;
    int lastDigit = 0;
    if (n == 0) {
      return 1;
    }
    n = Math.abs(n);
    while (n > 0) {
      lastDigit = n % 10;
      n = n / 10;
      counter++;
    }
    return counter;
  }
}