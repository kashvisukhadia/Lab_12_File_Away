import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;
import java.io.PrintWriter;
import java.io.IOException;
public class DataSaver {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> records = new ArrayList<>();
        int idNumber = 1;
        boolean done = false;
        boolean Continue = true;
        System.out.println("=================================");
        System.out.println("          DATA SAVER");
        System.out.println("=================================");

        while (Continue) {
            String firstName = SafeInput.getNonZeroLenString(in, "Enter first name");
            String lastName = SafeInput.getNonZeroLenString(in, "Enter last name");
            String email = SafeInput.getNonZeroLenString(in, "Enter email");
            int year = SafeInput.getRangedInt(in, "Enter year of birth", 1000, 2026);
            String id = String.format("%06d", idNumber);
            idNumber++;
            String record = firstName + ", " + lastName + ", " + id + ", " + email + ", " + year;
            records.add(record);
            Continue = SafeInput.getYNConfirm(in, "Add another record?");
        }

        System.out.println("\nAll records have been entered.");
        String fileName = SafeInput.getRegExString(in, "Enter file name (without .csv)", "^[A-Za-z0-9_-]+$");
        File outputFile = new File("src/" + fileName + ".csv");

        try (PrintWriter writer = new PrintWriter(outputFile)) {
            for (String record : records) {
                writer.println(record);
            }
            System.out.println("\n=================================");
            System.out.println("       FILE SAVED SUCCESSFULLY");
            System.out.println("=================================");
            System.out.println("File Name: " + outputFile.getName());
            System.out.println("Total Records: " + records.size());
            System.out.println("Location: " + outputFile.getPath());
        }
        catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }

        in.close();
    }
}
