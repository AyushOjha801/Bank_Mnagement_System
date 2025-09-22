package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Pin extends JFrame implements ActionListener {
    JButton dep1, back1;
    JPasswordField p1, p2;
    String pin;

    Pin (String pin) {

        this.pin = pin;

        ImageIcon atm = new ImageIcon(ClassLoader.getSystemResource("Icons/atm2.png"));
        Image i1 = atm.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
        ImageIcon i2 = new ImageIcon(i1);
        JLabel l2 = new JLabel(i2);
        l2.setBounds(0,0,1550,830);
        add(l2); //added atm image

        JLabel l1 = new JLabel("CHANGE YOUR PIN");
        l1.setForeground(Color.white);
        l1.setFont(new Font("System",Font.BOLD,14));
        l1.setBounds(430,180,400,35);
        l2.add(l1); // COPY PASTED SAME LABEL and image as we want same and will create 2 labels one for change one for new

        JLabel l11 = new JLabel("New PIN :");
        l11.setForeground(Color.white);
        l11.setFont(new Font("System",Font.BOLD,14));
        l11.setBounds(430,220,400,35);
        l2.add(l11);

        p1 = new JPasswordField();
        p1.setBounds(600,220,200,30);
        p1.setBackground(new Color(65,125,128));
        p1.setForeground(Color.white);
        p1.addActionListener(this);
        l2.add(p1);

        JLabel l111 = new JLabel("Re-Enter New PIN :");
        l111.setForeground(Color.white);
        l111.setFont(new Font("System",Font.BOLD,14));
        l111.setBounds(430,265,400,35);
        l2.add(l111);

        p2 = new JPasswordField();
        p2.setBounds(600,265,200,30);
        p2.setBackground(new Color(65,125,128));
        p2.setForeground(Color.white);
        p2.addActionListener(this);
        l2.add(p2); //kept the password field next to the labels


        dep1 = new JButton("CHANGE");
        dep1.setBounds(700,362,150,35);
        dep1.setBackground(new Color(65,125,128));
        dep1.setForeground(Color.white);
        dep1.addActionListener(this);  //copy pasted from deposit class as the bounds size everything needed to be same.
        l2.add(dep1);

        back1 = new JButton("BACK");
        back1.setBounds(700,406,150,35);
        back1.setBackground(new Color(65,125,128));
        back1.setForeground(Color.white);
        back1.addActionListener(this);
        l2.add(back1);




        setLayout(null);
        setSize(1550,1080);
        setLocation(0,0);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            String pin1 = p1.getText(); //whatever values we got from user from p1 we stored in pin1 i,e we get that.
            String pin2 = p2.getText();

            if (!pin1.equals(pin2)) { // means if both pins doesnot match enter and re enter one ..
                JOptionPane.showMessageDialog(this, "Entered PIN does not match");
                return;
            }
            if (e.getSource() == dep1) {
                if (p1.getText().equals("")) {
                    JOptionPane.showMessageDialog(this, "Enter New PIN");
                    return;  // if we not use return then after showing the message empty pin also may get updated as new pin
                    //so return is needed here show the message and go up that is to again entering pin.
                }
                if (p2.getText().equals("")) {
                    JOptionPane.showMessageDialog(this, "Re-Enter New PIN");
                    return;
                }

                connect c = new connect();
                String q1 = "update bank set pin = '" + pin1 + "' where pin = '" + pin + "'";  // After establishing connection from con updating the pin values in all the tables in database.
                String q2 = "update login set pin = '" + pin1 + "' where pin = '" + pin + "'";
                String q3 = "update signupthree set pin = '" + pin1 + "' where pin = '" + pin + "'";

                c.statement.executeUpdate(q1);
                c.statement.executeUpdate(q2);
                c.statement.executeUpdate(q3);

                JOptionPane.showMessageDialog(null, "PIN changed Successfully");

                new Main_class(pin);
                setVisible(false);

            }else if (e.getSource()==back1) {  // if user presses back button then this class will get off and will redirect to main class.

                new Main_class(pin);
                setVisible(false);
            }

        }catch (Exception E) {
            E.printStackTrace();

        }

    }
    public static void main(String[] args) {
        new Pin("");

    }
}

