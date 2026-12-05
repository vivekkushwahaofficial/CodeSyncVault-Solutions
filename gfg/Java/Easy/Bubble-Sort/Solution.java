class Solution {
  public void bubbleSort(int[] arr) {
    for (int i = arr.length - 1; i >= 0; i--) {
      for (int j = 0; j < i; j++) {
        if (arr[j] > arr[i]) {
          int temp = arr[j];
          arr[j] = arr[i];
          arr[i] = arr[i];
          arr[i] = temp;
        }
      }
    }
  }
}