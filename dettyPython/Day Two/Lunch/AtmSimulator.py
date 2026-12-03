balance = 1000.0
choice = ""

while choice != "4":
    print("\n--- ATM Menu ---")
    print("1. Deposit")
    print("2. Withdraw")
    print("3. Check Balance")
    print("4. Exit")

    choice = input("Choose an option (1-4): ")

    if choice == "1":
        amount = float(input("Enter deposit amount: "))
        if amount > 0:
            balance = balance + amount
            print(f"Deposited {amount:.2f}. New balance: {balance:.2f}")
        else:
            print("Deposit amount must be greater than 0.")
    elif choice == "2":
        amount = float(input("Enter withdrawal amount: "))
        if amount <= 0:
            print("Withdrawal amount must be greater than 0.")
        elif amount > balance:
            print(f"Insufficient funds! Available balance: {balance:.2f}")
        else:
            balance = balance - amount
            print(f"Withdrew {amount:.2f}. New balance: {balance:.2f}")
    elif choice == "3":
        print(f"Current balance: {balance:.2f}")
    elif choice == "4":
        print("Thank you for using the ATM. Goodbye!")
    else:
        print("Invalid option. Please choose between 1 and 4.")
