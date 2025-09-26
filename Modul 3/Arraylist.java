import java.util.ArrayList;
import java.util.Scanner;

public class Arraylist {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            ArrayList<String[]> data = new ArrayList<>();
            int choice;
            
            do {
                System.out.println("1. Input Data");
                System.out.println("2. Show Data");
                System.out.println("3. Delete Data");
                System.out.println("4. Exit");
                System.out.print("Your choice: ");
                choice = sc.nextInt(); sc.nextLine();
                
                switch (choice) {
                    case 1 -> inputData(sc, data);
                    case 2 -> showData(data);
                    case 3 -> deleteData(sc, data);
                }
            } while (choice != 4);
        }
    }

    
    static void inputData(Scanner sc, ArrayList<String[]> data) {
        String[] person = new String[3];
        System.out.print("Name  : ");  person[0] = sc.nextLine();
        System.out.print("Pass  : ");  person[1] = sc.nextLine();
        System.out.print("Phone : ");  person[2] = sc.nextLine();
        data.add(person);                   
        System.out.println("New data is added");
    }

    
    static void showData(ArrayList<String[]> data) {
        if (data.isEmpty()) {                
            System.out.println("No data exists!");
            return;
        }
        System.out.println("No  Name     Pass     Phone");
        for (int i = 0; i < data.size(); i++) { 
            String[] p = data.get(i);
            System.out.println((i+1) + "   " + p[0] + "   " + p[1] + "   " + p[2]);
        }
    }

    // 
    static void deleteData(Scanner sc, ArrayList<String[]> data) {
        if (data.isEmpty()) {
            System.out.println("No data to delete!");
            return;
        }
        System.out.print("Input data number to be deleted: ");
        int idx = sc.nextInt(); sc.nextLine();
        if (idx < 1 || idx > data.size()) {
            System.out.println("Invalid number!");
            return;
        }
        data.remove(idx - 1);                
        System.out.println("Data is removed");
    }
}
