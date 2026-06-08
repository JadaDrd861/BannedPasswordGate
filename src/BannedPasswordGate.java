import javax.swing.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class BannedPasswordGate {
     static void main() {
    List<String> bannedPass;
    String enterPass;
    //read txt file
    try {
        bannedPass = Files.readAllLines(Paths.get("banned-passwords"));
    } catch (IOException e) {
        JOptionPane.showMessageDialog(null, "Error: could not read 'banned-passwords'");
        return;
    }

    boolean passwordAccepted = false;

    // Loop
    for (int attempt = 0; attempt < 3; ++attempt) {
        enterPass = JOptionPane.showInputDialog("Enter password (Attempt " + attempt + " of 3): ");

        boolean isBanned = bannedPass.contains(enterPass);

        if (isBanned) {
            JOptionPane.showMessageDialog(null, "That password is on the banned list. Try Again please.");
        } else {
            JOptionPane.showMessageDialog(null, "Password Accepted");
            passwordAccepted = true;
            break;
        }
    }
    if (!passwordAccepted) {
        JOptionPane.showMessageDialog(null, "Access denied - too many attempts! Sorry charlie.");
    }
}
}
