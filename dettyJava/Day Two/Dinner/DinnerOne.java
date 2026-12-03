public class ArrayTasks {
    public static int findSecondLargest(int[] numbers) {
        if (numbers.length < 2) {
            System.out.println("Array must contain at least two elements.");
            return -1;
        }

        int largest;
        int secondLargest;
        
        if (numbers[0] > numbers[1]) {
            largest = numbers[0];
            secondLargest = numbers[1];
        } else {
            largest = numbers[1];
            secondLargest = numbers[0];
        }
        for (int i = 2; i < numbers.length; i++) {
            if (numbers[i] > largest) {
                secondLargest = largest;
                largest = numbers[i];
            } else if (numbers[i] > secondLargest && numbers[i] != largest) {
                secondLargest = numbers[i];
            }
        }

        return secondLargest;
    }
