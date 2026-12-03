function secondLargest(numbers) {
  let largest = -Infinity;
  let second = -Infinity;

  for (let i = 0; i < numbers.length; i++) {
    let current = numbers[i];
    if (current > largest) {
      second = largest;
      largest = current;
    } else if (current > second && current < largest) {
      second = current;
    }
  }

  return second;
}

console.log(secondLargest([10, 5, 20, 8, 20]));
