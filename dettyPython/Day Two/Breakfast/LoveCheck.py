def lovefunc(flower1, flower2):
    flower1_even = flower1 % 2 == 0
    flower2_even = flower2 % 2 == 0

    if flower1_even != flower2_even:
        return True
    else:
        return False
