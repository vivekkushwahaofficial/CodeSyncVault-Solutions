class Solution {
    static boolean isPrime(int n) {
        if(n == 2){
            return true;
        }
        int counter = 0;
        for(int i = 1; i <= Math.sqrt(n); i++){
            if(n % i == 0){
                counter++;
                if(n/i != i){
                    counter++;
                }
            }
        }
        if(counter == 2){
            return true;
        }
        return false;
    }
}