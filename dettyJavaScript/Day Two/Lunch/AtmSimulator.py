const initialBalance = 1000;

function runAtm(startingBalance) {
  let balance = startingBalance;
  let choice = "";

  while (choice !== "4") {
    choice = prompt(
      "ATM Menu:\n" +
      "1. Deposit\n" +
      "2. Withdraw\n" +
      "3. Check Balance\n" +
      "4. Exit\n" +
      "Choose an option (1-4):"
    );

    if (choice === "1") {
      const amount = Number(prompt("Enter deposit amount:"));
      if (Number.isNaN(amount) || amount <= 0) {
        console.log("Please enter a valid deposit amount greater than 0.");
      } else {
        balance = balance + amount;
        console.log("Deposited " + amount + ". New balance: " + balance);
      }
    } else if (choice === "2") {
      const amount = Number(prompt("Enter withdrawal amount:"));
      if (Number.isNaN(amount) || amount <= 0) {
        console.log("Please enter a valid withdrawal amount greater than 0.");
      } else if (amount > balance) {
        console.log("Insufficient funds! Available balance: " + balance);
      } else {
        balance = balance - amount;
        console.log("Withdrew " + amount + ". New balance: " + balance);
      }
    } else if (choice === "3") {
      console.log("Current balance: " + balance);
    } else if (choice === "4") {
      console.log("Thank you for using the ATM. Goodbye!");
    } else {
      console.log("Invalid option. Please choose 1, 2, 3, or 4.");
    }
  }
}

runAtm(initialBalance);
