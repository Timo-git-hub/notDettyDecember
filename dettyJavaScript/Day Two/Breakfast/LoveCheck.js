function lovefunc(flower1, flower2) {
  let flower1Even = flower1 % 2 === 0;
  let flower2Even = flower2 % 2 === 0;

  if (flower1Even !== flower2Even) {
    return true;
  } else {
    return false;
  }
}
console.log(lovefunc(1, 4));
