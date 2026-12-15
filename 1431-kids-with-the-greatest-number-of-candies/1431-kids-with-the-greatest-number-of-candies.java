class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int maxCandies=0;
        for(int candy : candies)
        {
            if(candy>maxCandies)
            {
                maxCandies=candy;
            }
        }

        List<Boolean> result = new ArrayList<>();
        for(int candy : candies)
        {
            result.add(candy+extraCandies>=maxCandies);
        }
        return result;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna