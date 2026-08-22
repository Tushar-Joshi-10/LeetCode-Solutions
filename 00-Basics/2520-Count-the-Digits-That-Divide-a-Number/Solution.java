class Solution {
    public int countDigits(int num) {
        int count = 0;
        int number = num;
        while(number > 0){
            int rem = number % 10;
            if(num % rem == 0){
                count++;
            } 
            number = number / 10;
        }

        return count;
    }
}