import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import java.sql.*;
public class Main {
    public static void main(String[] args) throws Exception {
        DBConnector db = new DBConnector();
        Connection connection = db.getConnection();
        if(connection!=null) {
            System.out.println("Connection Success!");
        }
        PasswordGenerator pg = new PasswordGenerator();
        PasswordServices ps = new PasswordServices(connection);
        Scanner in = new Scanner(System.in);
        int choice = 9;
        do {
            System.out.println("\nMenu: Password Manager");
            System.out.println("1. Generate Password");
            System.out.println("2. Save Password");
            System.out.println("3. Show All Passwords");
            System.out.println("4. Search Website");
            System.out.println("5. Update Password");
            System.out.println("6. Delete Password");
            System.out.println("7. Show Total Passwords");
            System.out.println("8. Show Passwords Created Today");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");
            String temp = in.nextLine();
            try {
                choice = Integer.parseInt(temp);
                switch(choice) {
                    case 1:
                        System.out.println("Enter requirements: ");
                        System.out.print("Enter password length: ");
                        int length = Integer.parseInt(in.nextLine());
                        while(length<5) {
                            System.out.println("Password length should be >= 5.");
                            System.out.print("Please enter password length again: ");
                            length = Integer.parseInt(in.nextLine());
                        }
                        System.out.print("Include uppercase letters? (y/n): ");
                        boolean useUpper = in.nextLine().equalsIgnoreCase("y");

                        System.out.print("Include lowercase letters? (y/n): ");
                        boolean useLower = in.nextLine().equalsIgnoreCase("y");

                        System.out.print("Include digits? (y/n): ");
                        boolean useDigits = in.nextLine().equalsIgnoreCase("y");

                        System.out.print("Include symbols? (y/n): ");
                        boolean useSymbol = in.nextLine().equalsIgnoreCase("y");

                        String generatedPassword = pg.generatePassword(length, useUpper, useLower, useDigits, useSymbol);
                        System.out.println("Generated Password: "+generatedPassword);

                        System.out.print("Do you want to save this password? (y/n): ");
                        boolean savePass = in.nextLine().equalsIgnoreCase("y");
                        if(savePass) {
                            System.out.print("Enter website: ");
                            String website = in.nextLine();
                            System.out.print("Enter username: ");
                            String username = in.nextLine();

                            ps.savePassword(website, username, generatedPassword);
                            System.out.println("Password Saved Successfully.");
                        } else {
                            System.out.println("Password not saved.");
                        }
                        break;

                    case 2:
                        System.out.print("Enter website: ");
                        String website = in.nextLine();
                        System.out.print("Enter username: ");
                        String username = in.nextLine();
                        System.out.print("Enter password: ");
                        String password = in.nextLine();

                        System.out.print("Do you want to save this password? (y/n): ");
                        boolean save = in.nextLine().equalsIgnoreCase("y");
                        if(save) {
                            ps.savePassword(website, username, password);
                            System.out.println("Password Saved Successfully.");
                        } else {
                            System.out.println("Password not saved.");
                        }
                        break;

                    case 3:
                        System.out.printf(
                                "%-5s %-20s %-25s %-20s %-25s%n",
                                "ID",
                                "Website",
                                "Username",
                                "Password",
                                "Created At"
                        );
                        System.out.println("----------------------------------------------------------------------------------------------");
                        for(Password p : ps.getAllPasswords()) {
                            System.out.printf(
                                    "%-5d %-20s %-25s %-20s %-25s%n",
                                    p.getId(),
                                    p.getWebsite(),
                                    p.getUsername(),
                                    p.getPassword(),
                                    p.getCreatedAt()
                            );
                        }
                        break;

                    case 4:
                        System.out.print("Enter at least one letter of website: ");
                        String website1 = in.nextLine();

                        System.out.printf(
                                "%-5s %-20s %-25s %-20s %-25s%n",
                                "ID",
                                "Website",
                                "Username",
                                "Password",
                                "Created At"
                        );
                        System.out.println("----------------------------------------------------------------------------------------------");
                        for(Password p : ps.searchWebsite(website1)) {
                            System.out.printf(
                                    "%-5d %-20s %-25s %-20s %-25s%n",
                                    p.getId(),
                                    p.getWebsite(),
                                    p.getUsername(),
                                    p.getPassword(),
                                    p.getCreatedAt()
                            );
                        }
                        break;

                    case 5:
                        System.out.println("Enter either ID/WEBSITE/USERNAME to update password:");
                        System.out.println("1. ID");
                        System.out.println("2. WEBSITE");
                        System.out.println("3. USERNAME");
                        System.out.print("Please select from above options!: ");
                        int temp1 = Integer.parseInt(in.nextLine());
                        if (temp1 == 1) {
                            System.out.print("Enter ID: ");
                            int id = Integer.parseInt(in.nextLine());
                            System.out.print("Enter new password: ");
                            String newPassword = in.nextLine();
                            ps.updatePasswordWithID(id, newPassword);
                        } else if (temp1 == 2) {
                            System.out.print("Enter Website: ");
                            String website2 = in.nextLine();
                            System.out.print("Enter new password: ");
                            String newPassword = in.nextLine();
                            ps.updatePasswordWithWebsite(website2, newPassword);
                        } else if (temp1 == 3) {
                            System.out.print("Enter Username: ");
                            String username1 = in.nextLine();
                            System.out.print("Enter new password: ");
                            String newPassword = in.nextLine();
                            ps.updatePasswordWithUsername(username1, newPassword);
                        } else {
                            System.out.println("Invalid choice! Please try again.");
                        }

                        break;

                    case 6:
                        System.out.print("Enter id to proceed deletion: ");
                        int id = Integer.parseInt(in.nextLine());

                        System.out.print("Confirm to delete this password? (y/n): ");
                        boolean ask = in.nextLine().equalsIgnoreCase("y");
                        if(ask) {
                            ps.deletePassword(id);
                            System.out.println("Password deleted.");
                        } else {
                            System.out.println("Password deletion aborted.");
                        }
                        break;

                    case 7:
                        int total = ps.getTotalPasswords();
                        System.out.println("Total passwords: "+total);
                        break;

                    case 8:
                        LocalDate today = LocalDate.now();
                        System.out.printf(
                                "%-5s %-20s %-25s %-20s %-25s%n",
                                "ID",
                                "Website",
                                "Username",
                                "Password",
                                "Created At"
                        );
                        System.out.println("----------------------------------------------------------------------------------------------");
                        for(Password p : ps.getPasswordsCreatedToday(today)) {
                            System.out.printf(
                                    "%-5d %-20s %-25s %-20s %-25s%n",
                                    p.getId(),
                                    p.getWebsite(),
                                    p.getUsername(),
                                    p.getPassword(),
                                    p.getCreatedAt()
                            );
                        }
                        break;

                    case 9:
                        System.out.println("Concluded");
                        break;

                    default:
                        System.out.println("Invalid choice. Please try again.");
                        break;
                }
            }
            catch(NumberFormatException e){
                System.out.println("Invalid choice.");
            }

        } while(choice!=9);

        db.closeConnection();
    }
}
