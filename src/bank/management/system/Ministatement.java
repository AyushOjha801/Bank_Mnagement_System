package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Ministatement extends JFrame implements ActionListener {

    String pin;
    JButton button;

    Ministatement (String pin){
        this.pin=pin;

        getContentPane().setBackground(new Color(225, 153, 153));
        setSize(400,600);
        setLocation(20,20);
        setLayout(null);

        JLabel l1 = new JLabel();
        l1.setBounds(20,140,400,200);
        add(l1);

        JLabel l2 = new JLabel("OJHA BANK");
        l2.setBounds(150,20,200,20);
        l2.setFont(new Font("System",Font.BOLD,14));
        add(l2);

        JLabel l3 = new JLabel();
        l3.setBounds(20,80,300,20);
        add(l3);

        JLabel l4 = new JLabel();
        l4.setBounds(20,400,300,20);
        add(l4);

        try {
            connect c = new connect();
            ResultSet resultset = c.statement.executeQuery("select * from login where pin = '"+pin+"'");
            while (resultset.next()){
                l3.setText("Card Number :" +resultset.getString("card_no").substring(0,4) + "XXXXXXXX" + resultset.getString("card_no").substring(12));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            int balance = 0;
            connect c = new connect();
            ResultSet resultSet = c.statement.executeQuery("select * from bank where pin = '" + pin + "'");
            while (resultSet.next()) {

                l1.setText(l1.getText() + "<html>" + resultSet.getString("date") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + resultSet.getString("type") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + resultSet.getString("amount") + "<br><br><html>");

                if (resultSet.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(resultSet.getString("amount"));
                } else {
                    balance -= Integer.parseInt(resultSet.getString("amount"));
                }
            }
            l4.setText("Your Total Balance is ₹ "+ balance);

        }catch (Exception e){
            e.printStackTrace();
        }
        button = new JButton("EXIT");
        button.setBounds(20,500,100,25);
        button.addActionListener(this);
        add(button);


        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);

    }

    public static void main(String[] args) {
        new Ministatement("");

    }
}

