import javax.swing.*;
import java.awt.*;

public class BankApp extends JFrame {
    private BankAccount user;

    public BankApp(BankManager manager, BankAccount user) {
        this.user = user;
        setTitle("Welcome " + user.getName());
        setSize(400, 320);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        JTextField amountField = new JTextField();
        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");
        JButton balanceBtn = new JButton("Check Balance");
        JTextArea output = new JTextArea(5, 20);
        output.setEditable(false);

        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));
        panel.add(new JLabel("Amount:"));
        panel.add(amountField);
        panel.add(depositBtn);
        panel.add(withdrawBtn);
        panel.add(balanceBtn);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(output), BorderLayout.CENTER);

        depositBtn.addActionListener(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText());
                user.deposit(amount);
                output.setText("₹" + amount + " deposited successfully.");
            } catch (Exception ex) {
                output.setText("Invalid amount.");
            }
        });

        withdrawBtn.addActionListener(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText());
                if (user.withdraw(amount)) {
                    output.setText("₹" + amount + " withdrawn successfully.");
                } else {
                    output.setText("Insufficient balance or invalid input.");
                }
            } catch (Exception ex) {
                output.setText("Invalid amount.");
            }
        });

        balanceBtn.addActionListener(e -> {
            output.setText("Current balance: ₹" + user.getBalance());
        });
    }
}
