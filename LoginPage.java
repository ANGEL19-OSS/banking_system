import javax.swing.*;
import java.awt.*;

public class LoginPage extends JFrame {
    private BankManager manager;

    public LoginPage(BankManager manager) {
        this.manager = manager;

        setTitle("Login / Signup");
        setSize(350, 220);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridLayout(5, 1, 8, 8));
        JTextField accNoField = new JTextField();
        JTextField nameField = new JTextField();
        JButton loginBtn = new JButton("Login or Signup");

        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.add(new JLabel("Enter Account Number:"));
        panel.add(accNoField);
        panel.add(new JLabel("Enter Your Name:"));
        panel.add(nameField);
        panel.add(loginBtn);
        add(panel);

        loginBtn.addActionListener(e -> {
            String accNo = accNoField.getText();
            String name = nameField.getText();

            if (accNo.isEmpty() || name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
                return;
            }

            BankAccount account = manager.findAccount(accNo);
            if (account == null) {
                
                account = new BankAccount(name, accNo);
                manager.addAccount(account);
                JOptionPane.showMessageDialog(this, "Account created.");
            } else if (!account.getName().equalsIgnoreCase(name)) {
                JOptionPane.showMessageDialog(this, "Wrong name for this account.");
                return;
            }

            dispose(); 
            new BankApp(manager, account).setVisible(true);
        });
    }
}
