import java.util.Scanner;
public class dinnerMenu{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter number of guests: ");
		int NumberOfGuests = input.nextInt();
		int SapaSize = 4;
		int SmallMoney = 6;
		int BigBoys = 8;
		int Odogwu = 12;
		int NumberOfboxes = 0;
		int leftover = 0;
		int price = 0;
		String menu = """
		1. Sapa size
		2. Small money
		3. Big boys
		4. Odogwu
		""";
		System.out.println(menu);
		int menuOption = input.nextInt();
		switch(menuOption){
			case 1 -> {
				if (NumberOfGuests % SapaSize == 0){
					NumberOfboxes = NumberOfGuests / SapaSize;
				} else{
					NumberOfboxes = (NumberOfGuests / SapaSize) + 1;
				}
				leftover = (NumberOfboxes * SapaSize) - NumberOfGuests;
				price = NumberOfboxes * 2500;
			}
			case 2 -> {
				if (NumberOfGuests % SmallMoney == 0){
					NumberOfboxes = NumberOfGuests / SmallMoney;
				} else{
					NumberOfboxes = (NumberOfGuests / SmallMoney) + 1;
				}
				leftover = (NumberOfboxes * SmallMoney) - NumberOfGuests;
				price = NumberOfboxes * 2900;
			}
			case 3 -> {
				if (NumberOfGuests % BigBoys == 0){
					NumberOfboxes = NumberOfGuests / BigBoys;
				} else{
					NumberOfboxes = (NumberOfGuests / BigBoys) + 1;
				}
				leftover = (NumberOfboxes * BigBoys) - NumberOfGuests;
				price = NumberOfboxes * 4000;
			}
			case 4 -> {
				if (NumberOfGuests % Odogwu == 0){
					NumberOfboxes = NumberOfGuests / Odogwu;
				} else{
					NumberOfboxes = (NumberOfGuests / Odogwu) + 1;
				}
				leftover = (NumberOfboxes * Odogwu) - NumberOfGuests;
				price = NumberOfboxes * 5200;
			}
		}
		System.out.println("Number of Boxes: " + NumberOfboxes);
		System.out.println("Leftovers: " + leftover);
		System.out.println("Price: " + price);
	}
}