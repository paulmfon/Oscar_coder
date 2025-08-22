number = 50

sum_formula = (number * (number + 1)) // 2
print(f"Sum using formula: {sum_formula}")


sum_loop = 0
for counter in range(1, number + 1):
    sum_loop += counter
print(f"Sum using loop: {sum_loop}")