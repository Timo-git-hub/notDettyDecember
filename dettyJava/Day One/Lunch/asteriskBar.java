import java.util.Scanner;
import java.util.Arrays;
public class asteriskBar{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		int count = 0;
		int newinput = 0;
		int [] number = new int[1000];
		while (newinput != 22){
			System.out.print("\nEnter number: ");
			newinput = input.nextInt();
			if (newinput >= 1 && newinput <= 15){
				number[count] = newinput;
				count++;
			}
		}
		for (int index = 0; index < count; index++) {
   			for (int innerindex = 0; innerindex < number[index]; innerindex++) {
        		System.out.print("*");
    		}
    System.out.println();
		}
	}
}
