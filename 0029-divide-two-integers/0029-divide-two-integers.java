class Solution {
    public int divide(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }
        boolean isNegative = (dividend < 0) ^ (divisor < 0);
        if (dividend > 0) dividend = -dividend;
        if (divisor > 0) divisor = -divisor;
        int quotient = 0;
        int halfMinValue = Integer.MIN_VALUE >> 1; 
        while (dividend <= divisor) {
            int value = divisor;
            int multiple = -1;
            while (value >= halfMinValue && dividend <= value + value) {
                value += value;
                multiple += multiple;
            }
            dividend -= value;
            quotient += multiple;
        }
        return isNegative ? quotient : -quotient;
    }
}