const secretNumber = 42;

function playGuessGame(target) {
  let guess;

  while (guess !== target) {
    guess = Number(prompt("Guess the secret number:"));

    if (Number.isNaN(guess)) {
      console.log("Please enter a valid number.");
    } else if (guess > target) {
      console.log("Too high! Try again.");
    } else if (guess < target) {
      console.log("Too low! Try again.");
    } else {
      console.log("Correct! You guessed the secret number.");
    }
  }
}

playGuessGame(secretNumber);
