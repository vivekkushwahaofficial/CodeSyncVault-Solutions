class Solution {
  public ArrayList<Integer> getDivisors(int n) {
    ArrayList<Integer> divisors = new ArrayList<>();
    for (int i = 1; i <= Math.sqrt(n); i++) {
      if (n % i == 0) {
        divisors.add(i);
        if ((n / i) != i) {
          divisors.add(n / i);
        }
      }
    }
    Collections.sort(divisors);
    return divisors;
  }
}