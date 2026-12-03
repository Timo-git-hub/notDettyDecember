const prompt = require("prompt-sync")();

function convertToUppercase(input) {
  return input.toUpperCase();
}

let sentence = prompt("Enter a string: ");
let result = convertToUppercase(sentence);
console.log("output => " + result);
