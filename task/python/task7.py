count = 0
for number in range(1, 101):
    if number % 7 == 0:
        count += 1
print(f"Numbers divisible by 7: {count}")