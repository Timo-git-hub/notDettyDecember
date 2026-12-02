const calculateDailyPay = function(successfulDeliveries) {
  const basePay = 5000;
  let amountPerParcel;

  if (successfulDeliveries >= 70) {
    amountPerParcel = 500;
  } else if (successfulDeliveries >= 60) {
    amountPerParcel = 250;
  } else if (successfulDeliveries >= 50) {
    amountPerParcel = 200;
  } else {
    amountPerParcel = 160;
  }

  return successfulDeliveries * amountPerParcel + basePay;
};
console.log(calculateDailyPay(80));
