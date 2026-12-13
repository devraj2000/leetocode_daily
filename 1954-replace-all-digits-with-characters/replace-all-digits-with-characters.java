
//The problem is pretty straightforward: for every odd index, replace the digit with the letter before it, shifted by that digit.The digit is stored as a character, and its code is 48 + digit (48 is ascii code for '0'). So adding the code of the previous letter and subtracting 48 gives exactly the code of the shifted letter.

class Solution {
    public String replaceDigits(String s) {
        char[] a = s.toCharArray();
        for (int i = 1; i < a.length; i += 2)
            a[i] = (char) (a[i] + a[i - 1] - '0');
        return new String(a);
    }
}