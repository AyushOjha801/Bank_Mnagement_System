package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class Fast_cash extends JFrame implements ActionListener {

    JButton b1, b2, b3, b4, b5, b6, b7;
    String pin;

    Fast_cash(String pin){
        ImageIcon atm = new ImageIcon(ClassLoader.getSystemResource("Icons/atm2.png"));
        Image i1 = atm.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
        ImageIcon i2 = new ImageIcon(i1);
        JLabel l2 = new JLabel(i2);
        l2.setBounds(0,0,1550,830);
        add(l2); //added atm image

        JLabel transaction = new JLabel("SELECT WITHDRAWAL AMOUNT");
        transaction.setForeground(Color.white);
        transaction.setFont(new Font("System",Font.BOLD,20));
        transaction.setBounds(480,180,700,35);
        l2.add(transaction); // added a label over the atm picture

        b1 = new JButton("₹ 100");
        b1.setForeground(Color.white);
        b1.setFont(new Font("Raleway",Font.BOLD,12));
        b1.setBackground(new Color(65,125,128));
        b1.addActionListener(this);
        b1.setBounds(410,270,150,35);
        l2.add(b1); // added deposit button.

        b2 = new JButton("₹ 500");
        b2.setForeground(Color.white);
        b2.setFont(new Font("Raleway",Font.BOLD,12));
        b2.setBackground(new Color(65,125,128));
        b2.addActionListener(this);
        b2.setBounds(410,315,150,35);
        l2.add(b2); // added fast cash button.

        b3 = new JButton("₹ 1000");
        b3.setForeground(Color.white);
        b3.setFont(new Font("Raleway",Font.BOLD,12));
        b3.setBackground(new Color(65,125,128));
        b3.addActionListener(this);
        b3.setBounds(410,360,150,35);
        l2.add(b3); // added pin change button.

        b4 = new JButton("₹ 2000");
        b4.setForeground(Color.white);
        b4.setFont(new Font("Raleway",Font.BOLD,12));
        b4.setBackground(new Color(65,125,128));
        b4.addActionListener(this);
        b4.setBounds(700,270,150,35);
        l2.add(b4); // added cash withdrawal button.

        b5 = new JButton("₹ 5000");
        b5.setForeground(Color.white);
        b5.setFont(new Font("Raleway",Font.BOLD,12));
        b5.setBackground(new Color(65,125,128));
        b5.addActionListener(this);
        b5.setBounds(700,315,150,35);
        l2.add(b5); // added MINI STATEMENT button.

        b6 = new JButton("₹ 10000");
        b6.setForeground(Color.white);
        b6.setFont(new Font("Raleway",Font.BOLD,12));
        b6.setBackground(new Color(65,125,128));
        b6.addActionListener(this);
        b6.setBounds(700,360,150,35);
        l2.add(b6); // added BALANCE ENQUIRY button.

        b7 = new JButton("BACK");
        b7.setForeground(Color.white);
        b7.setFont(new Font("Raleway",Font.BOLD,12));
        b7.setBackground(new Color(65,125,128));
        b7.addActionListener(this);
        b7.setBounds(700,405,150,35);
        l2.add(b7); // added EXIT button.

        setLayout(null);
        setSize(1550,1080);
        setLocation(0,0);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==b7){
            setVisible(false);
            new Main_class(pin);
        }else {
            String amount = ((JButton)e.getSource()).getText().substring(2);
            connect c = new connect();
            Date date = new Date();
            try {
                ResultSet resultSet = c.statement.executeQuery("select * from bank where pin = '" + pin + "'");
                int balance = 0;
                while (resultSet.next()) {
                    if (resultSet.getString("type").equals("Deposit")) {
                        balance += Integer.parseInt(resultSet.getString("amount"));
                    } else {
                        balance -= Integer.parseInt(resultSet.getString("amount"));
                    }
                }
                String num = "17";

                if (e.getSource() != b7 && balance < Integer.parseInt(amount)) {
                    JOptionPane.showMessageDialog(null, "Insufficient Balance");
                    return;
                }

                c.statement.executeUpdate("insert into bank values ('" + pin + "', '" + date + "', 'Withdrawal' , '" + amount + "')");
                JOptionPane.showMessageDialog(null, "₹" + amount + " Debited Successfully");


            }catch (Exception E) {
                E.printStackTrace();
            }
            setVisible(false);
            new Main_class(pin);
        }
    }
    public static void main(String[] args) {
        new Fast_cash("");
    }
}
