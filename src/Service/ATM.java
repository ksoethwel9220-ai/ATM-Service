package Service;

import java.util.Scanner;

public class ATM {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int truePassword = 232002;
		int attempt = 0;
		int currentBalance = 100_000;

		do {
			System.out.println("Enter Your Password ");
			int user = scanner.nextInt();
			if (user == truePassword) {
				System.out.println("==========MyBank Menu==========");
				System.out.println("    1.Check Balance");
				System.out.println("    2.Withdraw Cash");
				System.out.println("    3.Exit");
				while (user == truePassword) {
					System.out.println("Please choice the number that you want to do in this menu.");

					int chose = scanner.nextInt();
					if (chose == 1) {
						System.out.println("Your current balance : " + currentBalance);
					} else if (chose == 2) {
						System.out.print("Enter withdraw amount : ");
						int withdrawAmount = scanner.nextInt();
						if (currentBalance >= withdrawAmount && withdrawAmount > 0) {
							int result = currentBalance -= withdrawAmount;
							System.out.println("Remaining balance : " + result);
						} else if (currentBalance < withdrawAmount || withdrawAmount < 0) {
							System.out.println("There is something wrong.Please check your balance.");
						} else
							System.out.println(" ");
					} else if (chose == 3) {
						System.out.println("Thank You.Hava a nice day!");
						break;
					} else
						System.out.println("Something wrong.Try again.");
				}
				break;

			} else if (attempt == 2) {
				System.out.println("You were wrong 3 time.Your password was locked.");
			} else if (user != truePassword) {
				System.out.println("Your Password is wrong! Please try again.");
			}
			attempt++;
		} while (attempt < 3);
		scanner.close();
	}
}
