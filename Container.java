import java.util.*;

class sudlanan{
	private String ID;
	private String desc;
	private int weight;
	
	public sudlanan (String ID, String desc, int weight) {
	this.ID = ID;
	this.desc = desc;
	this.weight= weight;
	}
	public String toString() {
		return ID + "|" + desc + "|" + weight;
	}
}

class Ship {
	private String Name;
	private String Captain;
	
	
	public Ship (String Name, String Captain) {
		this.Name = Name;
		this.Captain = Captain;
		
	}
	
	public String toString() {
		return Name + "| Capt. " + Captain;
	}
}

public class Container {
	private static ArrayDeque <sudlanan> sudlananStack = new ArrayDeque <>();
	private static ArrayDeque <Ship> shipStack = new ArrayDeque<>();
	private static Scanner sc = new Scanner (System.in);
	
	public static void main (String[]args) {
		String choice;
		
		do {
			System.out.println("\nPort Container Management System");
			System.out.println("[1] Store Containers");
            System.out.println("[2] View port Containers");
            System.out.println("[3] Register arriving ship");
            System.out.println("[4] View waiting ships");
            System.out.println("[5] Load next ship");
            System.out.println("[0] Exit");
            System.out.print("Choice: ");
            int choice2 = sc.nextInt();
            sc.nextLine();
            
            switch (choice2) {
            
            case 1: storesudlanan(); break;
            case 2: viewsudlanan(); break;
            case 3: registerShip(); break;
            case 4: viewShips(); break;
            case 5: loadShips(); break;
            case 0: System.out.println ("Closing program>>"); return;
            
            	default: System.out.println("Invalid Choice. Try again");
            }
            System.out.println("Do you want to continue? [y/n]");
            choice = sc.nextLine().trim().toLowerCase();
		}while (choice.equals("y"));
	}
	
 static void storesudlanan() {
		System.out.print("Enter Container ID: ");
		String ID = sc.nextLine();
		System.out.print("Enter description: ");
		String desc = sc.nextLine();
		System.out.print("Enter weight (kg): ");
		int weight = sc.nextInt();
		sc.nextLine();
		
		sudlanan c = new sudlanan (ID, desc, weight);
		sudlananStack.push(c);
		System.out.println("Stored:" + c);
		
	}
	
	static void viewsudlanan() {
		if (sudlananStack.isEmpty()) {
			System.out.println("No Containers at port");
			return;
		}else {
			System.out.print("TOP >");
			for (sudlanan c: sudlananStack) {
				System.out.println(c);
			}
			System.out.println("< Bottom");
		}
	}
	static void registerShip() {
		System.out.print("Enter Ship name: ");
		String name = sc.nextLine();
		System.out.print("Enter Captain name: ");
		String Captain = sc.nextLine();
		
		Ship s = new Ship (name, Captain);
		shipStack.offer(s);
		System.out.println("Registered: " + s);
		
	}
	 static void viewShips() {
		if (shipStack.isEmpty()) {
			System.out.println("No ships waiting");
			return;
		}else {
			System.out.println("Front > ");
			for (Ship s: shipStack) {
				System.out.println(s);
			}
			System.out.println("< Rear");
		}
	}
	static void loadShips() {
		if (sudlananStack.isEmpty()) {
			System.out.println("No Containers available to load");
			return;
		}
		if (shipStack.isEmpty()) {
			System.out.println("No ships waiting to be loaded");
			return;
		}
		sudlanan c = sudlananStack.pop();
		Ship s = shipStack.poll();
		
		System.out.println("Loaded:" + c + "> " + s);
		System.out.println("Remaining Containers: " + sudlananStack.size());
		System.out.println("Remaining ships:" + shipStack.size());
	}
}
