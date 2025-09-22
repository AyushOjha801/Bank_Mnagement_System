package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Balance_enq extends JFrame implements ActionListener {
    JLabel l11;
    JButton but1;
    String pin;
    Balance_enq(String pin){
        this.pin=pin;

        ImageIcon atm = new ImageIcon(ClassLoader.getSystemResource("Icons/atm2.png"));
        Image i1 = atm.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
        ImageIcon i2 = new ImageIcon(i1);
        JLabel l2 = new JLabel(i2);
        l2.setBounds(0,0,1550,830);
        add(l2); //added atm image

        JLabel l1 = new JLabel("YOUR CURRENT BALANCE IS ₹ ");
        l1.setForeground(Color.white);
        l1.setFont(new Font("System",Font.BOLD,16));
        l1.setBounds(460,180,800,35);
        l2.add(l1);// here if we simply do add(l1) , then the label will come on class but not on image ,so to make it visible on image we are doing this.

        l11 = new JLabel();
        l11.setForeground(Color.white);
        l11.setFont(new Font("System",Font.BOLD,16));
        l11.setBounds(530,220,400,35);
        l2.add(l11);

        but1 = new JButton("Back");
        but1.setBounds(700,406,150,35);
        but1.setBackground(new Color(65,125,128));
        but1.setForeground(Color.white);
        but1.addActionListener(this);
        l2.add(but1);

        int balance = 0;

        try {
            connect c = new connect();
            ResultSet resultSet = c.statement.executeQuery("select * from bank where pin = '"+pin+"'");
            while (resultSet.next()) {

                if (resultSet.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(resultSet.getString("amount"));
                }else {
                    balance -= Integer.parseInt(resultSet.getString("amount"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        l11.setText("₹ "+balance);

        setLayout(null);
        setSize(1550,1080);
        setLocation(0,0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
        new Main_class(pin);

    }

    public static void main(String[] args) {
        new Balance_enq("");

    }
}
