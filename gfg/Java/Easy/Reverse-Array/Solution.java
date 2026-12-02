class Solution {
  void reverseArr(int[] arr, int left, int right) {
    if (left >= right) {
      return;
    }
    int temp = arr[left];
    arr[left] = arr[right];
    arr[right] = temp;
    reverseArr(arr, left + 1, right - 1);
  }
  public void reverseArray(int arr[]) { 
      reverseArr(arr, 0, arr.length - 1);
    }
}

// class Solution {
//   public void reverseArray(int arr[]) {
//     int i = 0;
//     int j = arr.length - 1;
//     while (i < j) {
//       int temp = arr[i];
//       arr[i] = arr[j];
//       arr[j] = temp;
//       i++;
//       j--;
//     }
//   }
// }