secret_number = 42
guess = None

while guess != secret_number:
    guess = int(input("Enter your guess: "))

    if guess > secret_number:
        print("Too high! Try again.")
    elif guess < secret_number:
        print("Too low! Try again.")
    else:
        print("Congratulations! You guessed the secret number.")
