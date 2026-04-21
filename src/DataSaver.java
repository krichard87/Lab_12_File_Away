import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class DataSaver {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> records = new ArrayList<>();

        String again = "Y";

        while (again.equalsIgnoreCase("Y")) {
            System.out.print("Enter first name: ");
            String firstName = input.nextLine();

            System.out.print("Enter last name: ");
            String lastName = input.nextLine();

            System.out.print("Enter ID number (6 digits): ");
            String idNumber = input.nextLine();

            System.out.print("Enter email: ");
            String email = input.nextLine();

            System.out.print("Enter year of birth: ");
            String yearOfBirth = input.nextLine();

            String record = firstName + "," + lastName + "," + idNumber + "," + email + "," + yearOfBirth;
            records.add(record);

            System.out.print("Do you want to enter another record? (Y/N): ");
            again = input.nextLine();
        }

        try {
            System.out.print("Enter output file name (without .csv): ");
            String fileName = input.nextLine();

            PrintWriter writer = new PrintWriter(new FileWriter("src/" + fileName + ".csv"));

            for (String record : records) {
                writer.println(record);
            }

            writer.close();
            System.out.println("File saved successfully to src/" + fileName + ".csv");
        } catch (Exception e) {
            System.out.println("Error writing file.");
            e.printStackTrace();
        }

        input.close();
    }
}
