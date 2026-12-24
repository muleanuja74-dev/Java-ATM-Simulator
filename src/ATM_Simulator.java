import java.util.*;

public class ATM_Simulator {

	public static void main(String[] args) {
		int correct = 0;
		double balance = 10000;
		Scanner sc = new Scanner(System.in);
		int pin = 0000;
		int valid = 0;
		do {
			System.out.println("Create a 4-digit pin: ");
			pin = sc.nextInt();
			if(pin>=1000 && pin <=9999) {
				System.out.println("Pin created successfully!");
				valid = 1;
			}
			else {
				System.out.println("The pin should be 4-digit.");
			}
		}while(valid == 0);
		
		for(int i=0;i<3;i++) {
			System.out.println("Enter your pin: ");
			int entered_pin = sc.nextInt();
			
			if(entered_pin == pin) {
				correct = 1;
				break;
			}
			else {
				System.out.println("Invalid pin entered! Try again");
				System.out.println("Total remaining attempts: "+ (2-i));
			}
		}
		if(correct==0) {
			System.out.println("Due to multiple invalid attempt, Your Account is Locked!");
			sc.close();
			return;
		}
		else {
			System.out.println("Welcome! You have Successfully loged in your account.");
		}
		
		//menu
		int choice;
		double dep = 0;
		double wit = 0;
		do {
			System.out.println("========== WELCOME TO JAVA BANK ==========");
			System.out.println("1. Check Balance");
			System.out.println("2. Deposit Money");
			System.out.println("3. Withdraw Money");
			System.out.println("4. Change PIN");
			System.out.println("5. Exit");
			System.out.println("===========================================");
			System.out.println("Enter your choice: ");
			choice = sc.nextInt();
			
			switch(choice) {
			case 1:
				//Display balance
				System.out.println("Your account balance is "+ balance);
				break;
				
			case 2:
				//deposit money 
				int move = 0;
				do {
					System.out.println("Enter the ammount you want to deposit: ");
					dep = sc.nextDouble();
					if(dep<=0) {
						System.out.println("Invalid amount entered!! please eneter a valid amount.");
					}
					else {
						balance += dep;
						move = 1;
						System.out.println(dep + " credited to your account.");
					}
				}while(move == 0);
				break;
				
			case 3:
				//Withdraw
				int ahead = 0;
				do {
					System.out.println("Enter the ammount you want to withdraw: ");
					wit = sc.nextDouble();
					if(wit<=0 || wit>balance) {
						System.out.println("Invalid amount entered!! please eneter a valid amount.");
					}
					else {
						balance -= wit;
						ahead = 1;
						System.out.println(wit + " debited from your account.");
					}
				}while(ahead == 0);
				break;
				
			case 4:
				//Change pin
				int crt = 0;
				for(int i=0;i<3;i++) {
					System.out.println("Enter your current pin: ");
					int entered_pin = sc.nextInt();
					
					if(entered_pin == pin) {
						crt = 1;
						break;
					}
					else {
						System.out.println("Invalid pin entered! Try again");
						System.out.println("Total remaining attempts: "+ (2-i));
					}
				}
				if(crt == 0) {
					System.out.println("Due to multiple invalid attempt, Your Account is Locked!");
					sc.close();
					return;
				}
				else {
					int vld = 0;
					int new_pin;
					do {
						System.out.println("Create a new 4-digit pin: ");
						new_pin = sc.nextInt();
						
						if(new_pin >= 1000 && new_pin <=9999) {
							vld = 1;
						}
						else {
							System.out.println("The pin should be 4-digit.");
						}
					}while(vld == 0);
					
					System.out.println("Enter the new pin again for conformation: ");
					int conf_pin = sc.nextInt();
					
					if(new_pin == conf_pin && new_pin != pin) {
						pin = new_pin;
						System.out.println("Pin changed successfully!!");
					}
					else if(new_pin == pin) {
						System.out.println("The new pin cannot be equal to previous pin");
					}
					else {
						System.out.println("The Conformation pin doesen't match the new pin. Password change was unsuccessfull!");
					}
				}
				break;
				
			case 5:
				break;
				
				default:
					System.out.println("Invalid option entered! Please enter value between 1 and 5.");
			}
			
		}while(choice != 5);
		
		System.out.println("Thank you!!");
		
		sc.close();
	}
}
