import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class ATM extends Frame implements ActionListener {

    TextField pin, amount, display;
    Button login, withdraw, deposit, checkBalance, history, clear, quit;

    double accountBalance = 10000;
    ArrayList<String> transactions = new ArrayList<>();

    Color bg = new Color(24, 26, 32);
    Color panel = new Color(35, 38, 48);
    Color accent = new Color(90, 170, 255);
    Color text = new Color(240, 240, 245);
    Color green = new Color(80, 220, 150);
    Color red = new Color(255, 100, 100);

    Font titleFont = new Font("SansSerif", Font.BOLD, 26);
    Font normalFont = new Font("SansSerif", Font.PLAIN, 15);
    Font buttonFont = new Font("SansSerif", Font.BOLD, 12);

    ATM() {
        setTitle("ATM Banking System");
        setSize(600, 500);
        setBackground(bg);
        setLayout(new BorderLayout(15, 15));

        Label title = new Label("ATM BANKING SYSTEM", Label.CENTER);
        title.setFont(titleFont);
        title.setForeground(accent);

        Label subtitle = new Label("Secure • Simple • Fast", Label.CENTER);
        subtitle.setFont(normalFont);
        subtitle.setForeground(text);

        Panel header = new Panel(new GridLayout(2, 1));
        header.setBackground(bg);
        header.add(title);
        header.add(subtitle);

        pin = new TextField();
        pin.setEchoChar('*');
        pin.setFont(normalFont);

        amount = new TextField();
        amount.setFont(normalFont);

        display = new TextField();
        display.setEditable(false);
        display.setFont(normalFont);
        display.setForeground(green);
        display.setBackground(panel);

        Panel input = new Panel(new GridLayout(2, 2, 10, 10));
        input.setBackground(bg);

        Label pinLabel = new Label("PIN");
        Label amountLabel = new Label("AMOUNT");

        pinLabel.setForeground(text);
        amountLabel.setForeground(text);

        input.add(pinLabel);
        input.add(pin);
        input.add(amountLabel);
        input.add(amount);

        login = new Button("LOGIN");
        withdraw = new Button("WITHDRAW");
        deposit = new Button("DEPOSIT");
        checkBalance = new Button("BALANCE");
        history = new Button("HISTORY");
        clear = new Button("CLEAR");
        quit = new Button("QUIT");

        styleButton(login, accent);
        styleButton(withdraw, accent);
        styleButton(deposit, green);
        styleButton(checkBalance, accent);
        styleButton(history, accent);
        styleButton(clear, panel);
        styleButton(quit, red);

        Panel buttons = new Panel(new FlowLayout(FlowLayout.CENTER, 6, 8));
        buttons.setBackground(bg);

        buttons.add(login);
        buttons.add(withdraw);
        buttons.add(deposit);
        buttons.add(checkBalance);
        buttons.add(history);
        buttons.add(clear);
        buttons.add(quit);

        Panel center = new Panel(new BorderLayout(15, 15));
        center.setBackground(bg);
        center.add(input, BorderLayout.NORTH);
        center.add(buttons, BorderLayout.CENTER);

        Panel status = new Panel(new BorderLayout());
        status.setBackground(bg);

        Label statusLabel = new Label("STATUS", Label.CENTER);
        statusLabel.setForeground(text);
        statusLabel.setFont(buttonFont);

        status.add(statusLabel, BorderLayout.NORTH);
        status.add(display, BorderLayout.CENTER);

        add(header, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
        add(status, BorderLayout.SOUTH);

        login.addActionListener(this);
        withdraw.addActionListener(this);
        deposit.addActionListener(this);
        checkBalance.addActionListener(this);
        history.addActionListener(this);
        clear.addActionListener(this);
        quit.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    void styleButton(Button b, Color c) {
        b.setFont(buttonFont);
        b.setBackground(c);
        b.setForeground(Color.WHITE);
    }

    boolean validLogin() {
        if (!pin.getText().equals("1234")) {
            display.setText("Invalid PIN");
            display.setForeground(red);
            return false;
        }
        return true;
    }

    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == login) {
                if (validLogin()) {
                    display.setText("Login successful");
                    display.setForeground(green);
                }
            }

            if (e.getSource() == withdraw) {
                if (!validLogin()) return;

                double x = Double.parseDouble(amount.getText());

                if (x > 0 && x <= accountBalance) {
                    accountBalance -= x;
                    transactions.add("Withdraw: Rs." + x);
                    display.setText("Withdrawn Rs." + x +
                            " | Balance: Rs." + accountBalance);
                    display.setForeground(green);
                } else {
                    display.setText("Insufficient balance");
                    display.setForeground(red);
                }
            }

            if (e.getSource() == deposit) {
                if (!validLogin()) return;

                double x = Double.parseDouble(amount.getText());

                if (x > 0) {
                    accountBalance += x;
                    transactions.add("Deposit: Rs." + x);
                    display.setText("Deposited Rs." + x +
                            " | Balance: Rs." + accountBalance);
                    display.setForeground(green);
                } else {
                    display.setText("Invalid amount");
                    display.setForeground(red);
                }
            }

            if (e.getSource() == checkBalance) {
                if (!validLogin()) return;

                display.setText(
                    "Available Balance: Rs." + accountBalance
                );
                display.setForeground(green);
            }

            if (e.getSource() == history) {
                if (!validLogin()) return;

                display.setText(
                    transactions.isEmpty()
                    ? "No transactions yet"
                    : String.join(" | ", transactions)
                );
                display.setForeground(text);
            }

            if (e.getSource() == clear) {
                pin.setText("");
                amount.setText("");
                display.setText("");
            }

            if (e.getSource() == quit)
                System.exit(0);

        } catch (Exception ex) {
            display.setText("Enter a valid amount");
            display.setForeground(red);
        }
    }

    public static void main(String[] args) {
        new ATM();
    }
}