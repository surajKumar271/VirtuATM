package VirtuATM;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class MiniStatement extends JFrame implements ActionListener {

    JButton exit;
    JLabel card, balanceLabel;
    JTextArea transactionArea;
    JScrollPane scroll;
    String pinnumber;

    MiniStatement(String pinnumber) {
        this.pinnumber = pinnumber;

        setTitle("Mini Statement");
        setLayout(null);

        JLabel bank = new JLabel("Indian Bank");
        bank.setFont(new Font("System", Font.BOLD, 20));
        bank.setBounds(150, 20, 200, 30);
        add(bank);

        card = new JLabel();
        card.setFont(new Font("System", Font.PLAIN, 14));
        card.setBounds(20, 70, 400, 25);
        add(card);

        // ✅ Use monospaced font for alignment + scrollbar for long lists
        transactionArea = new JTextArea();
        transactionArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        transactionArea.setEditable(false);

        scroll = new JScrollPane(transactionArea);
        scroll.setBounds(20, 110, 440, 350);
        scroll.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        add(scroll);

        balanceLabel = new JLabel();
        balanceLabel.setFont(new Font("System", Font.BOLD, 15));
        balanceLabel.setBounds(20, 470, 400, 25);
        add(balanceLabel);

        // ===== Fetch Card Number =====
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from login where PIN = '" + pinnumber + "'");
            while (rs.next()) {
                String cardno = rs.getString("Cardnumber");
                card.setText("Card Number: " + cardno.substring(0, 4) + "XXXXXXXX" + cardno.substring(12));
            }
        } catch (Exception e) {
            System.out.println("Card Fetch Error: " + e);
        }

        // ===== Fetch Transactions and Balance =====
        try {
            int balance = 0;
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("select * from bank where PIN = '" + pinnumber + "'");

            StringBuilder sb = new StringBuilder();
            sb.append(String.format("%-28s %-12s %10s\n", "Date", "Type", "Amount"));
            sb.append("------------------------------------------------------------\n");

            while (rs.next()) {
                String date = rs.getString("date");
                String type = rs.getString("type");
                String amount = rs.getString("amount");

                sb.append(String.format("%-28s %-12s Rs %-7s\n", date, type, amount));

                if (type.equalsIgnoreCase("Deposit")) {
                    balance += Integer.parseInt(amount);
                } else {
                    balance -= Integer.parseInt(amount);
                }
            }

            transactionArea.setText(sb.toString());
            balanceLabel.setText("Your Current Balance: Rs " + balance);

        } catch (Exception e) {
            System.out.println("Transaction Fetch Error: " + e);
        }

        // ===== Exit Button =====
        exit = new JButton("BACK");
        exit.addActionListener(this);
        exit.setBounds(190, 520, 100, 30);
        add(exit);

        // ===== Frame Settings =====
        getContentPane().setBackground(Color.WHITE);
        setSize(600, 600);
        setLocation(20, 20);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource()==exit){
            setVisible(false);
            new Transaction(pinnumber).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new MiniStatement("").setVisible(true);
    }
}
