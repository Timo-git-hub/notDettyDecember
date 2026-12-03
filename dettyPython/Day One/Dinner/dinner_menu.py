number_of_guests = int(input("Enter number of guests: "))
sapa_size = 4
small_money = 6
big_boys = 8
odogwu = 12
number_of_boxes = 0
left_over = 0
price = 0
menu = """
	1. Sapa size
	2. Small money
	3. Big boys
	4. odogwu
	"""
print(menu)
menu_option = int(input()) 
match(menu_option):
	case 1 :
		if (number_of_guests % sapa_size == 0):
			number_of_boxes = number_of_guests / sapa_size
		else:
			number_of_boxes = (number_of_guests / sapa_size) + 1
		left_over = (number_of_boxes * sapa_size) - number_of_guests
		price = number_of_boxes * 2500
	case 2 :
		if number_of_guests % small_money == 0:
			number_of_boxes = number_of_guests / small_money
		else:
			number_of_boxes = (number_of_guests / small_money) + 1
		left_over = (number_of_boxes * small_money) - number_of_guests
		price = number_of_boxes * 2900
	case 3 :
		if number_of_guests % big_boys == 0 :
			number_of_boxes = number_of_guests / big_boys
		else:
			number_of_boxes = (number_of_guests / big_boys) + 1
		left_over = (number_of_boxes * big_boys) - number_of_guests
		price = number_of_boxes * 4000
	case 4 :
		if number_of_guests % odogwu == 0 :
			number_of_boxes = number_of_guests / odogwu
		else :
			number_of_boxes = (number_of_guests / odogwu) + 1
		left_over = (number_of_boxes * odogwu) - number_of_guests
		price = number_of_boxes * 5200
print("Number of Boxes: " + str(number_of_boxes))
print("left_overs: " + str(left_over))
print("Price: " + str(price))