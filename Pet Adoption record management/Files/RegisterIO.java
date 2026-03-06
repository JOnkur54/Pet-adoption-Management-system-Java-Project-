package Files;

import java.io.*;

public class RegisterIO {
    public static void writeUserInfoToFile(String firstName, String lastName, String userName, String email, String password) {
        try {
            // Ensure the directory exists
            File dir = new File("./Files");
            if (!dir.exists()) {
                dir.mkdirs();  // Create directory if not exists
            }

            // Open file in append mode
            File file = new File("./Files/users.txt");
            FileWriter fw = new FileWriter(file, true);
            BufferedWriter bw = new BufferedWriter(fw);
            PrintWriter pw = new PrintWriter(bw);

            // Write user info
            String line = firstName + ";" + lastName + ";" + userName + ";" + email + ";" + password;
            pw.println(line);

            // Close resources
            pw.flush();
            pw.close();

            System.out.println("User information saved successfully.");
        } catch (IOException ex) {
            System.out.println("Error while saving user information: " + ex.getMessage());
        }
    }
}
