import java.util.Scanner;

public class Arraylist_Tradisional {
   
    static final int MAX = 100;

   
    static String[] name = new String[MAX];
    static String[] pass = new String[MAX];
    static String[] phone = new String[MAX];

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int count = 0; 
            int choice;
            
            do {
                System.out.println("1. Input Data");
                System.out.println("2. Show Data");
                System.out.println("3. Delete Data");
                System.out.println("4. Exit");
                System.out.print("Your choice: ");
                choice = sc.nextInt(); sc.nextLine();
                
                switch (choice) {
                    case 1 -> count = inputData(sc, name, pass, phone, count);
                    case 2 -> showData(name, pass, phone, count);
                    case 3 -> count = deleteData(sc, name, pass, phone, count);
                }
            } while (choice != 4);
        } 
    }

   
    static int inputData(Scanner sc, String[] name, String[] pass, String[] phone, int count) {
        if (count >= name.length) {
            System.out.println("Storage is full!");
            return count;
        }
        System.out.print("Name  : ");  name[count]  = sc.nextLine();
        System.out.print("Pass  : ");  pass[count]  = sc.nextLine();
        System.out.print("Phone : ");  phone[count] = sc.nextLine();
        System.out.println("New data is added");
        return count + 1;
    }

    
    static void showData(String[] name, String[] pass, String[] phone, int count) {
        if (count == 0) {
            System.out.println("No data exists!");
            return;
        }
        System.out.println("No  Name     Pass     Phone");
        for (int i = 0; i < count; i++) {
            System.out.println((i+1) + "   " + name[i] + "   " + pass[i] + "   " + phone[i]);
        }
    }

    
    static int deleteData(Scanner sc, String[] name, String[] pass, String[] phone, int count) {
        if (count == 0) {
            System.out.println("No data to delete!");
            return count;
        }
        System.out.print("Input data number to be deleted: ");
        int idx = sc.nextInt(); sc.nextLine();
        if (idx < 1 || idx > count) {
            System.out.println("Invalid number!");
            return count;
        }
        int p = idx - 1; 
        
        for (int i = p; i < count - 1; i++) {
            name[i]  = name[i+1];
            pass[i]  = pass[i+1];
            phone[i] = phone[i+1];
        }
        
        name[count-1] = pass[count-1] = phone[count-1] = null;
        System.out.println("Data is removed");
        return count - 1;
    }
}
