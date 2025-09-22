package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

public class Deposit extends JFrame implements ActionListener {
    String pin;
    TextField textdeposit ;
    JButton dep1, back1 ; // buttons for deposit and back


    Deposit(String pin){
        this.pin=pin;

        ImageIcon atm = new ImageIcon(ClassLoader.getSystemResource("Icons/atm2.png"));
        Image i1 = atm.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
        ImageIcon i2 = new ImageIcon(i1);
        JLabel l2 = new JLabel(i2);
        l2.setBounds(0,0,1550,830);
        add(l2); //added atm image

        JLabel l1 = new JLabel("ENTER AMOUNT YOU WANT TO DEPOSIT");
        l1.setForeground(Color.white);
        l1.setFont(new Font("System",Font.BOLD,14));
        l1.setBounds(480,180,400,35);
        l2.add(l1); // here if we simply do add(l1) , then the label will come on class but not on image ,so to make it visible on image we are doing this.

        textdeposit = new TextField();
        textdeposit.setBackground(new Color(65,125,128));
        textdeposit.setForeground(Color.white);
        textdeposit.setFont(new Font("Raleway",Font.BOLD,18));
        textdeposit.setBounds(500,220,250,25);
        l2.add(textdeposit);

        dep1 = new JButton("DEPOSIT");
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
            if (e.getSource()==dep1){
                if (textdeposit.getText().equals("")){
                    JOptionPane.showMessageDialog(null,"Please enter your Deposit Amount");
                }else {
                    connect c = new connect(); //for establishing the connection as connection class named as con.
                    c.statement.executeUpdate("insert into bank values ("+pin+", '"+date+"', 'Deposit', '"+amount+"')"); //here we inserting vals to the database,
                    // and should be in same sequence as in database table
                    JOptionPane.showMessageDialog(null,"₹ " +amount+ " Deposited Sucessfully");
                    setVisible(false);
                    new Main_class(pin);
                } //this all happens if user selects dep1 button that is deposit
            } else if (e.getSource()==back1){
                setVisible(false);
                new Main_class(pin);
            }

        } catch (Exception E) {
            E.printStackTrace();
        }
    }
    public static void main(String[] args) {
        new Deposit("");

    }
}

