
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
public class Managestaff {
    private ArrayList<StaffAccount> Stafflist= new  ArrayList<>();
    private Scanner sc = new Scanner(System.in);
    private int count=1;
    public void manageStaffMenu() {
        int choice;
        do {
            System.out.println("\n=== Manage Staff Menu ===");
            System.out.println("1. Add Staff");
            System.out.println("2. View Staff List");
            System.out.println("3. Update Staff");
            System.out.println("4. Remove Staff");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addStaff();
                    break;
                case 2:
                    showStaffList();
                    break;
                case 3:
                    updateStaff();
                    break;
                case 4:
                    removeStaff();
                    break;
                case 0:
                    System.out.println("Returning to main menu...");
                    break;
                default:
                    System.out.println("Invalid choice....!");
            }
        } while (choice != 0);
    }
    public void addStaff (){
        System.out.print("Enter Username: ");
        String username = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();
        System.out.print("Enter Phone Number: ");
        String phoneNumber = sc.nextLine();
        
        StaffAccount s = new StaffAccount(username, password, phoneNumber);
        s.setDateHired(LocalDate.now().toString());
        s.setId(count++);
        Stafflist.add(s);
        System.out.println("New Staff Add Sucessfully : Username: "+username+" PhoneNUmber:"+phoneNumber);  
    }

    public void showStaffList() {

        System.out.println("---------------------Staff Dashbaord------------------");
        System.out.println("ID\tUsername\tPhone\t\tDate Hired");
        System.out.println("------------------------------------------------------");
        for (StaffAccount s : Stafflist) {
            System.out.println(s.getId() + "\t" 
                               + s.getUsername() + "\t\t" 
                               + s.getPhoneNumber() + "\t\t" 
                               + s.getDateHired());
        }
    }
    public void updateStaff(){
        showStaffList();
        System.out.println("Enter THe StaffID to Update:");
        int id=sc.nextInt();
        sc.nextLine();
        StaffAccount staff = null;
        for (StaffAccount s : Stafflist) {
            if (s.getId() == id) {
                staff = s;
                break;
            }
        }

        if (staff != null) {
            System.out.print("Enter new Username: ");
            String username=sc.nextLine();
            staff.setusername(username);
            System.out.print("Enter new Password: ");
            String Password=sc.nextLine();
            staff.setpassword(Password);
            System.out.print("Enter new phone number: ");
            String phone = sc.nextLine();
            staff.setphoneNumber(phone);
            System.out.println("Staff updated....!");
        } else {
            System.out.println("Staff not found!");
        }
    }

    public void removeStaff(){
        showStaffList();
        System.out.println("Enter THe StaffID to Update:");
        int id=sc.nextInt();
        sc.nextLine();
        StaffAccount staff = null;
        for (StaffAccount s : Stafflist) {
            if (s.getId() == id) {
                staff = s;
                break;
            }
        }
         if (staff != null) {
            System.out.println("Are you sure you want to remove " + staff.getUsername() + "? (Y/N)");
            String confirm = sc.nextLine();
                if (confirm.equalsIgnoreCase("Y")) {
                    Stafflist.remove(staff);
                    System.out.println("Staff removed successfully!");
                } else {
                    System.out.println("Remove cancelled.");
                }
         }else{
            System.out.println("Staff is not FOund....!");
         }

        
    }

    


}
