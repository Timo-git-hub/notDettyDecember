const prompt = require('prompt-sync')();
let NumberOfGuest = prompt("Enter number of guest: ")
let SapaSize = 4;
let SmallMoney = 6;
let BigBoy = 8;
let Odogwu = 12;
let LeftOver = 0;
let NumberOfBox = 0;
let price = 0;
console.log("\n1. Sapa Size" +"\n2. Small Money" +"\n3. Big Boys" +"\n4. Odogwu");
let MenuOption = Number(prompt("Enter your Choice: "));
switch (MenuOption) {
  case 1:
    if (NumberOfGuest % SapaSize === 0) {
      NumberOfBox = NumberOfGuest / SapaSize;
    } else {
      NumberOfBox = (NumberOfGuest / SapaSize) + 1;
    }
    LeftOver = NumberOfBox * SapaSize - NumberOfGuest;
    price = NumberOfBox * 2500;
    break;
  case 2:
    if (NumberOfGuest % SmallMoney === 0) {
      NumberOfBox = NumberOfGuest / SmallMoney;
    } else {
      NumberOfBox = (NumberOfGuest / SmallMoney) + 1;
    }
    LeftOver = NumberOfBox * SmallMoney - NumberOfGuest;
    price = NumberOfBox * 2900;
    break;
  case 3:
    if (NumberOfGuest % BigBoy === 0) {
      NumberOfBox = NumberOfGuest / BigBoy;
    } else {
      NumberOfBox = (NumberOfGuest / BigBoy) + 1;
    }
    LeftOver = NumberOfBox * BigBoy - NumberOfGuest;
    price = NumberOfBox * 4000;
    break;
  case 4:
    if (NumberOfGuest % Odogwu === 0) {
      NumberOfBox = NumberOfGuest / Odogwu;
    } else {
      NumberOfBox = (NumberOfGuest / Odogwu) + 1;
    }
    LeftOver = NumberOfBox * Odogwu - NumberOfGuest;
    price = NumberOfBox * 5200;
    break;
 }

console.log("The Number of boxes of pizza to buy " + NumberOfBox);
console.log("The left overs " + LeftOver);
console.log("The price is " + price);

