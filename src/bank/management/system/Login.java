package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    JLabel label1 , label2 , label3; //used to add card no and pin
    JTextField textfield2; // used to add the text field for card no, range and all
    JPasswordField passwordfield3;// for pin
    JButton button1 , button2 , button3,button4;

    Login(){
        super("Bank Management System"); // The Heading , comes at the top so is written ,
        // just below the constructor and above all methods.

        // Started adding images from Icons folder and naming the variable as per the image selected.
        ImageIcon bank = new ImageIcon(ClassLoader.getSystemResource("Icons/bank.png"));
        Image i1 = bank.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i2 = new ImageIcon(i1);
        JLabel l1 = new JLabel(i2);
        l1.setBounds(350,10,100,100);
        add(l1); // Done adding bank image.

        // Adding second image which will be at bottom right named card
        ImageIcon card = new ImageIcon(ClassLoader.getSystemResource("Icons/card.png"));
        Image ii1 = card.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon ii2 = new ImageIcon(ii1);
        JLabel ll1 = new JLabel(ii2);
        ll1.setBounds(730,350,100,100);
        add(ll1); // Done adding card image

        // Added another card image to the bottom left , and for that x=10 as it is close to left,
        // and y=350 because it is at bottom
        ImageIcon cards = new ImageIcon(ClassLoader.getSystemResource("Icons/Cards.png"));
        Image iii1 = cards.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon iii2 = new ImageIcon(iii1);
        JLabel lll1 = new JLabel(iii2);
        lll1.setBounds(10,350,100,100);
        add(lll1); // done adding another card image

        // using label for welcome and the for buttons also
        label1 = new JLabel("WELCOME TO THE ATM");
        label1.setForeground(Color.white);
        label1.setFont(new Font("Times New Roman",Font.BOLD,30));
        label1.setBounds(230,125,450,40);
        add(label1); // done with welcome text.


        // for card no and pin
        label2 = new JLabel("CARD NO: ");
        label2.setForeground(Color.white);
        label2.setFont(new Font("Cambria",Font.BOLD,26));
        label2.setBounds(130,190,375,30);
        add(label2);

        textfield2 = new JTextField(15);
        textfield2.setFont(new Font("Arial",Font.BOLD,16));
        textfield2.setBounds(300,190,230,30);
        add(textfield2); //added the textfield for card no.

        label3 = new JLabel("PIN: ");
        label3.setForeground(Color.white);
        label3.setFont(new Font("Cambria",Font.BOLD,26));
        label3.setBounds(130,230,375,30);
        add(label3); // done adding card no and pin

        passwordfield3=new JPasswordField(15);
        passwordfield3.setBounds(300,230,230,30);
        passwordfield3.setFont(new Font("Arial",Font.BOLD,16));
        add(passwordfield3); //added password field also

        button1 = new JButton("SIGN IN");
        button1.setFont(new Font("Times New Roman" , Font.BOLD , 14));
        button1.setForeground(Color.white);
        button1.setBackground(Color.BLACK);
        button1.setBounds(300,300,100,30);
        button1.addActionListener(this); // action lister will tell us on which button user has clicked
        add(button1); // done adding sign in button.

        button2 = new JButton("CLEAR");
        button2.setFont(new Font("Times New Roman",Font.BOLD,14));
        button2.setForeground(Color.white);
        button2.setBackground(Color.BLACK);
        button2.setBounds(450,300,100,30);
        button2.addActionListener(this);
        add(button2); // added clear button

        button3 = new JButton("SIGN UP");
        button3.setFont(new Font("Times New Roman",Font.BOLD,14));
        button3.setForeground(Color.white);
        button3.setBackground(Color.BLACK);
        button3.setBounds(375,350,100,30);
        button3.addActionListener(this);
        add(button3);

        // Adding background image here , it should be same size of the interface so width and height are same
        // and X and Y are set 0 because we want full screen to have that image.
        ImageIcon background = new ImageIcon(ClassLoader.getSystemResource("Icons/backbg.png"));
        Image iiii1 = background.getImage().getScaledInstance(850,480,Image.SCALE_DEFAULT);
        ImageIcon iiii2 = new ImageIcon(iiii1);
        JLabel llll1 = new JLabel(iiii2);
        llll1.setBounds(0,0,850,480);
        add(llll1); // done adding background image.

        setLayout(null);
        setSize(850,480);
        setUndecorated(true); // for removal of the cross and basically notch
        setLocation(350,200);
        setVisible(true); // this will always be written below all which i need to display.

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == button1){
                connect c = new connect();
                String cardno = textfield2.getText(); //here whatever user will give card no in textfield ,
                String pin = passwordfield3.getText(); // we will store it in a string to chcek with the database entry.
                String q = "select * from login where card_no = '"+cardno+"' and pin = '"+pin+"'";
                ResultSet result = c.statement.executeQuery(q); // when we insert values we use update, here we want to take out so using query
                if (result.next()){
                    setVisible(false); // if user gave correct pin and card it will redirect to main class that is atm..
                    new Main_class(pin);
                } else {
                    JOptionPane.showMessageDialog(null, "Incorrect Card Number or Pin"); // if user gives wrong pin or card no.

                }

            }else if (e.getSource() == button2){
                textfield2.setText(""); // if user presses button 2 that is clear it will do empty string
                passwordfield3.setText("");
            } else if (e.getSource() == button3) {
                new Signup();
                setVisible(false); //if pressed button 3 it will open signup page and login page will not be visible

            }

        } catch (Exception E) {
            E.printStackTrace();
        }
    }
    public static void main(String[] args) {
        new Login();
    }

}



