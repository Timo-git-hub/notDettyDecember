numbers = []

while True:
    user_input = int(input("Enter a number between 1 and 15 (or 22 to stop): "))

    if user_input == 22:
        break
    elif 1 <= user_input <= 15:
        numbers.append(user_input)
    else:
        print("Invalid input. Please enter a number from 1 to 15, or 22 to stop.")

print("\nAsterisk Bars:")
for count in numbers:
    print("*" * count)
