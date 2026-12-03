function countNegatives(numbers) {
  let count = 0;

  for (let i = 0; i < numbers.length; i++) {
    if (numbers[i] < 0) {
      count += 1;
    }
  }

  return count;
}

console.log(countNegatives([3, -1, 0, -7, 4, -2]));
