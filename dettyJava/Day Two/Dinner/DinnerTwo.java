    public static int countNegatives(int[] numbers) {
        int negativeCount = 0; // counter for negative numbers

        for (int number : numbers) {
            if (number < 0) {
                negativeCount++; // increment count if number is negative
            }
        }

        return negativeCount;
    }
