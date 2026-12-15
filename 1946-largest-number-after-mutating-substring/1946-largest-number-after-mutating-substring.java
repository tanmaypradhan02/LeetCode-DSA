class Solution {
    public String maximumNumber(String num, int[] change) {
        char[] arr = num.toCharArray();

        boolean started = false;

        for (int i = 0; i < arr.length; i++) {
            int digit = arr[i] - '0';
            int mapped = change[digit];

            if (mapped > digit) {
                arr[i] = (char)(mapped + '0');
                started = true;
            }
            else if (mapped == digit && started) {
                arr[i] = (char)(mapped + '0');
            }
            else if (mapped < digit && started) {
                break;
            }
            else if (mapped < digit) {
                continue;
            }
        }

        return new String(arr);
    }
}