class Solution {
  void printNum(int i, int n) {
    if (i > n) {
      return;
    }
    System.out.print("GFG");
    System.out.print(" ");
    printNum(i + 1, n);
  }
  void printGfg(int n) { printNum(1, n); }
}