let number = 50;

let sumFormula = (number * (number + 1)) / 2;
console.log(`Sum using formula: ${sumFormula}`);


let sumLoop = 0;
for (let counter = 1; counter <= number; counter++) {
    sumLoop += counter;
}
console.log(`Sum using loop: ${sumLoop}`);