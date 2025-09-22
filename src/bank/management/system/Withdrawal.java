package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class Withdrawal extends JFrame implements ActionListener {

    String pin;
    TextField textdeposit ;
    JButton dep1, back1 ;

    Withdrawal(String pin){

        this.pin=pin;

        ImageIcon atm = new ImageIcon(ClassLoader.getSystemResource("Icons/atm2.png"));
        Image i1 = atm.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
        ImageIcon i2 = new ImageIcon(i1);
        JLabel l2 = new JLabel(i2);
        l2.setBounds(0,0,1550,830);
        add(l2); //added atm image

        JLabel l1 = new JLabel("MAXIMUM WITHDRAWAL AMOUNT IS ₹ 10,000");
        l1.setForeground(Color.white);
        l1.setFont(new Font("System",Font.BOLD,16));
        l1.setBounds(460,180,800,35);
        l2.add(l1);// here if we simply do add(l1) , then the label will come on class but not on image ,so to make it visible on image we are doing this.

        JLabel l11 = new JLabel("ENTER YOUR AMOUNT");
        l11.setForeground(Color.white);
        l11.setFont(new Font("System",Font.BOLD,16));
        l11.setBounds(530,220,400,35);
        l2.add(l11);

        textdeposit = new TextField();
        textdeposit.setBackground(new Color(65,125,128));
        textdeposit.setForeground(Color.white);
        textdeposit.setFont(new Font("Raleway",Font.BOLD,18));
        textdeposit.setBounds(500,260,250,25);
        l2.add(textdeposit); //copy pasted same of deposit class so names are same like them.

        dep1 = new JButton("WITHDRAW");
        dep1.setBounds(700,362,150,35);
        dep1.setBackground(new Color(65,125,128));
        dep1.setForeground(Color.white);
        dep1.addActionListener(this);
        l2.add(dep1); //button added for deposit

        back1 = new JButton("BACK");
        back1.setBounds(700,406,150,35);
        back1.setBackground(new Color(65,125,128));
        back1.setForeground(Color.white);
        back1.addActionListener(this);
        l2.add(back1); //button added for deposit also

        setLayout(null);
        setSize(1550,1080);
        setLocation(0,0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            String amount = textdeposit.getText();
            Date date = new Date();

            if (e.getSource()==dep1){  //if user presses dep1 button that is withdrawal the next actions will happen
                if (textdeposit.getText().equals("")){
                    JOptionPane.showMessageDialog(null,"Please enter the amount you want to Withdraw");

                } else {
                    connect c = new connect();
                    ResultSet result = c.statement.executeQuery("select * from bank where pin = '"+pin+"'");
                    int balance = 0;
                    while (result.next()) {
                        if (result.getString("type").equals("Deposit")) {
                            balance += Integer.parseInt(result.getString("amount"));
                        }else {
                            balance -= Integer.parseInt(result.getString("amount"));
                        }
                    }
                    if (balance < Integer.parseInt(amount)) {
                        JOptionPane.showMessageDialog(null,"Insufficient Balance");
                        return;
                    }
                    c.statement.executeUpdate("insert into bank values ("+pin+", '"+date+"', 'Withdrawal', '"+amount+"')");
                    JOptionPane.showMessageDialog(null,"₹" + amount+ " Debited Successfully");
                    setVisible(false);
                    new Main_class(pin);
                }
            }
            else if (e.getSource()==back1){
                setVisible(false);
                new Main_class(pin);
            }
        }
        catch (Exception E) {

        }
    }

    public static void main(String[] args) {
        new Withdrawal("");

    }
}

