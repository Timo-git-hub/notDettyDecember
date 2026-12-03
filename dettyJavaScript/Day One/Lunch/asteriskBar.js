const makeAsterisks = function(count) {
  let bar = "";
  for (let i = 0; i < count; i++) {
    bar += "*";
  }
  return bar;
};

let bars = "";

while (true) {
  let input = Number(prompt("Enter a number between 1 and 15 (or 22 to stop):"));

  if (input === 22) {
    break;
  } else if (input >= 1 && input <= 15) {
    bars += makeAsterisks(input) + "\n";
  } else {
    console.log("Invalid input. Enter a number from 1 to 15, or 22 to stop.");
  }
}

console.log(bars);
