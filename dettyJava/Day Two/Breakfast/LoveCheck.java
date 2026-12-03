import java.util.Scanner;
public class LoveCheck{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter Amount of Petals in Sarah's flower: ");
		int flowerOne = input.nextInt();
		System.out.print("Enter Amount of Petals in Timmy's flower: ");
		int flowerTwo = input.nextInt();
		System.out.println(inLove(flowerOne,flowerTwo));
	}
	public static boolean inLove (int flowerOne, int flowerTwo){
		if ((flowerOne %2 == 0 && flowerTwo % 2 !=0) || (flowerOne % 2 != 0 && flowerTwo%2 == 0)){
			return true;
		}
		else{
			return false;
		}
		
	}
}
