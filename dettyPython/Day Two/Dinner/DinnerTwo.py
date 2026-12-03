def count_negatives(numbers):
    negative_count = 0

    for number in numbers:
        if number < 0:
            negative_count += 1

    return negative_count
