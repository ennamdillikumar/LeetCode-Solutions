class Solution {
    public int maximum69Number (int num) {
        char []digits=String.valueOf(num).toCharArray();
        for(int i=0;i<digits.length;i++)
        {
            if(digits[i] == '6')
            {
                digits[i] = '9';
                break;
            }
       }
            return Integer.parseInt(new String(digits));
        }
}
        
    


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna